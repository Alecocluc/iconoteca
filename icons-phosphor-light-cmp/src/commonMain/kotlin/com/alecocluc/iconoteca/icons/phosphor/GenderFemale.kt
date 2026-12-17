package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GenderFemale: ImageVector
    get() {
        if (_GenderFemale != null) {
            return _GenderFemale!!
        }
        _GenderFemale = ImageVector.Builder(
            name = "GenderFemale",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 96f)
                arcToRelative(78f, 78f, 0f, true, false, -84f, 77.75f)
                verticalLineTo(202f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(34f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(173.75f)
                arcTo(78.09f, 78.09f, 0f, false, false, 206f, 96f)
                close()
                moveTo(62f, 96f)
                arcToRelative(66f, 66f, 0f, true, true, 66f, 66f)
                arcTo(66.08f, 66.08f, 0f, false, true, 62f, 96f)
                close()
            }
        }.build()
        return _GenderFemale!!
    }

@Suppress("ObjectPropertyName")
private var _GenderFemale: ImageVector? = null
