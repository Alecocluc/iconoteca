package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DatabaseSearch32: ImageVector
    get() {
        if (_DatabaseSearch32 != null) {
            return _DatabaseSearch32!!
        }
        _DatabaseSearch32 = ImageVector.Builder(
            name = "DatabaseSearch32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 7f)
                curveToRelative(0f, -2.76f, -4.92f, -5f, -11f, -5f)
                reflectiveCurveTo(5f, 4.24f, 5f, 7f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 2.76f, 4.92f, 5f, 11f, 5f)
                curveToRelative(1.82f, 0f, 3.54f, -0.2f, 5.06f, -0.56f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -3.62f, -1.49f)
                curveToRelative(-0.47f, 0.03f, -0.95f, 0.05f, -1.44f, 0.05f)
                arcToRelative(17.4f, 17.4f, 0f, false, true, -6.95f, -1.29f)
                curveTo(7.19f, 25.87f, 7f, 25.11f, 7f, 25f)
                verticalLineTo(9.88f)
                curveTo(9f, 11.16f, 12.28f, 12f, 16f, 12f)
                curveToRelative(3.72f, 0f, 7f, -0.84f, 9f, -2.12f)
                verticalLineToRelative(5.24f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2f, 1.29f)
                verticalLineTo(7f)
                close()
                moveToRelative(-2f, 0f)
                curveToRelative(0f, 0.11f, -0.2f, 0.87f, -2.05f, 1.71f)
                arcTo(17.4f, 17.4f, 0f, false, true, 16f, 10f)
                arcToRelative(17.4f, 17.4f, 0f, false, true, -6.95f, -1.29f)
                curveTo(7.19f, 7.87f, 7f, 7.11f, 7f, 7f)
                curveToRelative(0f, -0.11f, 0.2f, -0.87f, 2.05f, -1.71f)
                arcTo(17.4f, 17.4f, 0f, false, true, 16f, 4f)
                curveToRelative(2.82f, 0f, 5.27f, 0.52f, 6.95f, 1.29f)
                curveTo(24.81f, 6.13f, 25f, 6.89f, 25f, 7f)
                close()
                moveToRelative(-3f, 21f)
                curveToRelative(1.3f, 0f, 2.5f, -0.41f, 3.48f, -1.1f)
                lineToRelative(3.31f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-3.32f, -3.32f)
                arcTo(6f, 6f, 0f, true, false, 22f, 28f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _DatabaseSearch32!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseSearch32: ImageVector? = null
