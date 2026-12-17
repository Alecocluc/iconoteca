package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AutoMode: ImageVector
    get() {
        if (_AutoMode != null) {
            return _AutoMode!!
        }
        _AutoMode = ImageVector.Builder(
            name = "AutoMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.03f, 3.56f)
                curveToRelative(-1.67f, -1.39f, -3.74f, -2.3f, -6.03f, -2.51f)
                verticalLineToRelative(2.01f)
                curveToRelative(1.73f, 0.19f, 3.31f, 0.88f, 4.61f, 1.92f)
                lineToRelative(1.42f, -1.42f)
                close()
                moveTo(11f, 3.06f)
                verticalLineTo(1.05f)
                curveToRelative(-2.29f, 0.2f, -4.36f, 1.12f, -6.03f, 2.51f)
                lineToRelative(1.42f, 1.42f)
                arcTo(8.928f, 8.928f, 0f, false, true, 11f, 3.06f)
                close()
                moveTo(4.98f, 6.39f)
                lineTo(3.56f, 4.97f)
                curveTo(2.17f, 6.64f, 1.26f, 8.71f, 1.05f, 11f)
                horizontalLineToRelative(2.01f)
                curveToRelative(0.19f, -1.73f, 0.88f, -3.31f, 1.92f, -4.61f)
                close()
                moveTo(20.94f, 11f)
                horizontalLineToRelative(2.01f)
                curveToRelative(-0.21f, -2.29f, -1.12f, -4.36f, -2.51f, -6.03f)
                lineToRelative(-1.42f, 1.42f)
                arcTo(8.928f, 8.928f, 0f, false, true, 20.94f, 11f)
                close()
                moveTo(7f, 12f)
                lineToRelative(3.44f, 1.56f)
                lineTo(12f, 17f)
                lineToRelative(1.56f, -3.44f)
                lineTo(17f, 12f)
                lineToRelative(-3.44f, -1.56f)
                lineTo(12f, 7f)
                lineToRelative(-1.56f, 3.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 21f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, -7.46f, -4f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.7f)
                curveToRelative(1.99f, 2.84f, 5.27f, 4.7f, 9f, 4.7f)
                curveToRelative(4.87f, 0f, 9f, -3.17f, 10.44f, -7.56f)
                lineToRelative(-1.96f, -0.45f)
                curveTo(19.25f, 18.48f, 15.92f, 21f, 12f, 21f)
                close()
            }
        }.build()
        return _AutoMode!!
    }

@Suppress("ObjectPropertyName")
private var _AutoMode: ImageVector? = null
