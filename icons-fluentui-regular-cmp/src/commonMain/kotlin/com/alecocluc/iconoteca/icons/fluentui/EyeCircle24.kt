package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeCircle24: ImageVector
    get() {
        if (_EyeCircle24 != null) {
            return _EyeCircle24!!
        }
        _EyeCircle24 = ImageVector.Builder(
            name = "EyeCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveTo(12f, 7f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, 4.28f, 1.97f)
                arcToRelative(7.8f, 7.8f, 0f, false, true, 1.22f, 1.57f)
                curveToRelative(0.27f, 0.47f, 0.5f, 1f, 0.5f, 1.46f)
                curveToRelative(0f, 0.46f, -0.23f, 1f, -0.5f, 1.46f)
                curveToRelative(-0.3f, 0.5f, -0.7f, 1.06f, -1.22f, 1.57f)
                arcTo(6.2f, 6.2f, 0f, false, true, 12f, 17f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, -4.28f, -1.97f)
                arcToRelative(7.8f, 7.8f, 0f, false, true, -1.22f, -1.57f)
                curveTo(6.23f, 13f, 6f, 12.46f, 6f, 12f)
                curveToRelative(0f, -0.46f, 0.23f, -1f, 0.5f, -1.46f)
                curveToRelative(0.3f, -0.5f, 0.7f, -1.06f, 1.22f, -1.57f)
                arcTo(6.2f, 6.2f, 0f, false, true, 12f, 7f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -3.22f, 1.53f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, -1.22f, 1.76f)
                curveToRelative(-0.03f, 0.06f, -0.04f, 0.12f, -0.05f, 0.16f)
                lineTo(7.5f, 12f)
                verticalLineToRelative(0.05f)
                lineToRelative(0.06f, 0.16f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, 1.22f, 1.76f)
                curveToRelative(0.86f, 0.86f, 2f, 1.53f, 3.22f, 1.53f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, 3.22f, -1.53f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, 1.22f, -1.76f)
                curveToRelative(0.03f, -0.06f, 0.04f, -0.12f, 0.05f, -0.16f)
                lineToRelative(0.01f, -0.05f)
                verticalLineToRelative(-0.05f)
                lineToRelative(-0.06f, -0.16f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, -1.22f, -1.76f)
                arcTo(4.7f, 4.7f, 0f, false, false, 12f, 8.5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _EyeCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _EyeCircle24: ImageVector? = null
