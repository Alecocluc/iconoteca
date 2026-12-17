package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.UpdateDisabled: ImageVector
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
                moveTo(20.94f, 13f)
                arcToRelative(8.865f, 8.865f, 0f, false, true, -1.33f, 3.79f)
                lineToRelative(-1.47f, -1.47f)
                curveToRelative(0.38f, -0.71f, 0.65f, -1.49f, 0.77f, -2.32f)
                horizontalLineToRelative(2.03f)
                close()
                moveTo(8.67f, 5.84f)
                arcTo(7.06f, 7.06f, 0f, false, true, 12f, 5f)
                arcToRelative(7.01f, 7.01f, 0f, false, true, 5.74f, 3f)
                horizontalLineTo(15f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.36f)
                curveTo(17.35f, 4.32f, 14.83f, 3f, 12f, 3f)
                curveToRelative(-1.76f, 0f, -3.4f, 0.51f, -4.78f, 1.39f)
                lineToRelative(1.45f, 1.45f)
                close()
                moveTo(11f, 7f)
                verticalLineToRelative(1.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(8.78f, 15.61f)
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
            }
        }.build()
        return _UpdateDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _UpdateDisabled: ImageVector? = null
