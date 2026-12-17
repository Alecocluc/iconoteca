package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PlayDisabled: ImageVector
    get() {
        if (_PlayDisabled != null) {
            return _PlayDisabled!!
        }
        _PlayDisabled = ImageVector.Builder(
            name = "PlayDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.1f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(5.9f, 5.9f)
                verticalLineToRelative(6.35f)
                curveToRelative(0f, 0.79f, 0.87f, 1.27f, 1.54f, 0.84f)
                lineToRelative(3.45f, -2.2f)
                lineToRelative(6.08f, 6.08f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
                moveToRelative(15.58f, 9.33f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.69f)
                lineTo(9.54f, 5.98f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -0.84f, -0.11f)
                lineToRelative(7.75f, 7.75f)
                lineToRelative(1.23f, -0.78f)
                close()
            }
        }.build()
        return _PlayDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PlayDisabled: ImageVector? = null
