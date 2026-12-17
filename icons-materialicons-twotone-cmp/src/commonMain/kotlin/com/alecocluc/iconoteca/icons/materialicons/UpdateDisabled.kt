package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.UpdateDisabled: ImageVector
    get() {
        if (_UpdateDisabled != null) {
            return _UpdateDisabled!!
        }
        _UpdateDisabled = ImageVector.Builder(
            name = "UpdateDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.67f, 5.84f)
                lineTo(7.22f, 4.39f)
                arcTo(8.86f, 8.86f, 0f, false, true, 12f, 3f)
                curveToRelative(2.74f, 0f, 5.19f, 1.23f, 6.84f, 3.16f)
                lineTo(21f, 4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                lineToRelative(2.41f, -2.41f)
                curveTo(16.12f, 6.02f, 14.18f, 5f, 12f, 5f)
                curveToRelative(-1.2f, 0f, -2.34f, 0.31f, -3.33f, 0.84f)
                close()
                moveTo(13f, 7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(7f)
                close()
                moveToRelative(6.78f, 15.61f)
                lineToRelative(-3f, -3f)
                arcTo(8.973f, 8.973f, 0f, false, true, 12f, 21f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, -9f)
                curveToRelative(0f, -1.76f, 0.51f, -3.4f, 1.39f, -4.78f)
                lineToRelative(-3f, -3f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
                close()
                moveToRelative(-4.46f, -4.46f)
                lineTo(5.84f, 8.67f)
                arcTo(7.06f, 7.06f, 0f, false, false, 5f, 12f)
                curveToRelative(0f, 3.86f, 3.14f, 7f, 7f, 7f)
                curveToRelative(1.2f, 0f, 2.34f, -0.31f, 3.32f, -0.85f)
                close()
                moveTo(20.94f, 13f)
                horizontalLineToRelative(-2.02f)
                curveToRelative(-0.12f, 0.83f, -0.39f, 1.61f, -0.77f, 2.32f)
                lineToRelative(1.47f, 1.47f)
                curveToRelative(0.7f, -1.12f, 1.17f, -2.41f, 1.32f, -3.79f)
                close()
            }
        }.build()
        return _UpdateDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _UpdateDisabled: ImageVector? = null
