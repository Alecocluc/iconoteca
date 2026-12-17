package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ModeEditOutline: ImageVector
    get() {
        if (_ModeEditOutline != null) {
            return _ModeEditOutline!!
        }
        _ModeEditOutline = ImageVector.Builder(
            name = "ModeEditOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 21f)
                horizontalLineToRelative(3.75f)
                lineTo(17.81f, 9.94f)
                lineToRelative(-3.75f, -3.75f)
                lineTo(3f, 17.25f)
                verticalLineTo(21f)
                close()
                moveToRelative(2f, -2.92f)
                lineToRelative(9.06f, -9.06f)
                lineToRelative(0.92f, 0.92f)
                lineTo(5.92f, 19f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.92f)
                close()
                moveTo(18.37f, 3.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-1.83f, 1.83f)
                lineToRelative(3.75f, 3.75f)
                lineToRelative(1.83f, -1.83f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.34f, -2.34f)
                close()
            }
        }.build()
        return _ModeEditOutline!!
    }

@Suppress("ObjectPropertyName")
private var _ModeEditOutline: ImageVector? = null
