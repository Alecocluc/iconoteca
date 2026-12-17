package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldProhibited20: ImageVector
    get() {
        if (_ShieldProhibited20 != null) {
            return _ShieldProhibited20!!
        }
        _ShieldProhibited20 = ImageVector.Builder(
            name = "ShieldProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.28f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 3.9f, 2.3f, 6.73f, 6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0f)
                lineToRelative(0.07f, -0.03f)
                curveToRelative(-0.55f, -0.4f, -1.02f, -0.9f, -1.38f, -1.48f)
                curveTo(5.6f, 14.86f, 4f, 12.56f, 4f, 9.5f)
                verticalLineTo(5.43f)
                arcToRelative(15.97f, 15.97f, 0f, false, false, 5.6f, -2.08f)
                lineToRelative(0.4f, -0.25f)
                lineToRelative(0.4f, 0.25f)
                arcTo(15.97f, 15.97f, 0f, false, false, 16f, 5.43f)
                verticalLineTo(8.6f)
                curveToRelative(0.36f, 0.18f, 0.7f, 0.4f, 1f, 0.66f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, -2.42f)
                close()
                moveToRelative(0.42f, 13.52f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.9f, 4.9f)
                close()
                moveToRelative(0.7f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
                moveToRelative(2.1f, 1.7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
            }
        }.build()
        return _ShieldProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldProhibited20: ImageVector? = null
