package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldDismiss20: ImageVector
    get() {
        if (_ShieldDismiss20 != null) {
            return _ShieldDismiss20!!
        }
        _ShieldDismiss20 = ImageVector.Builder(
            name = "ShieldDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.28f, 2.08f)
                curveToRelative(1.94f, 1.3f, 4.03f, 2.1f, 6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, true, 17f, 5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 3.9f, -2.3f, 6.73f, -6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0f)
                curveTo(5.31f, 16.23f, 3f, 13.39f, 3f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, false, 6.3f, -2.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.55f, 0f)
                close()
                moveTo(8.03f, 6.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(8.94f, 10f)
                lineToRelative(-1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(10f, 11.06f)
                lineToRelative(1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(11.06f, 10f)
                lineToRelative(1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(10f, 8.94f)
                lineTo(8.03f, 6.97f)
                close()
            }
        }.build()
        return _ShieldDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldDismiss20: ImageVector? = null
