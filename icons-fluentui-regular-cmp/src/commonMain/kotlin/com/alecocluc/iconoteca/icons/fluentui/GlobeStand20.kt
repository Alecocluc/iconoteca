package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeStand20: ImageVector
    get() {
        if (_GlobeStand20 != null) {
            return _GlobeStand20!!
        }
        _GlobeStand20 = ImageVector.Builder(
            name = "GlobeStand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.52f)
                arcToRelative(7f, 7f, 0f, false, true, 6.48f, 6.48f)
                horizontalLineToRelative(0.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.52f)
                arcToRelative(7f, 7f, 0f, false, true, -6.48f, 6.48f)
                verticalLineTo(18f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.02f)
                arcToRelative(7f, 7f, 0f, false, true, -6.48f, -6.48f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.52f)
                arcTo(7f, 7f, 0f, false, true, 9.5f, 3.02f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-1.99f, 9.5f)
                curveToRelative(0.05f, 1.62f, 0.35f, 3.04f, 0.79f, 4.06f)
                curveToRelative(0.24f, 0.55f, 0.5f, 0.94f, 0.74f, 1.18f)
                curveToRelative(0.23f, 0.23f, 0.38f, 0.26f, 0.46f, 0.26f)
                curveToRelative(0.08f, 0f, 0.23f, -0.03f, 0.46f, -0.26f)
                curveToRelative(0.24f, -0.24f, 0.5f, -0.63f, 0.74f, -1.18f)
                curveToRelative(0.44f, -1.02f, 0.74f, -2.44f, 0.79f, -4.06f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-3.99f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 4.27f, 5.25f)
                curveToRelative(-0.72f, -1.17f, -1.22f, -3.07f, -1.28f, -5.25f)
                horizontalLineTo(4.02f)
                close()
                moveToRelative(8.97f, 0f)
                curveToRelative(-0.06f, 2.18f, -0.56f, 4.08f, -1.28f, 5.25f)
                arcToRelative(6f, 6f, 0f, false, false, 4.27f, -5.25f)
                horizontalLineToRelative(-2.99f)
                close()
                moveTo(8.3f, 4.25f)
                arcTo(6f, 6f, 0f, false, false, 4.02f, 9.5f)
                horizontalLineToRelative(2.99f)
                curveToRelative(0.06f, -2.18f, 0.56f, -4.08f, 1.28f, -5.25f)
                close()
                moveTo(10f, 4f)
                curveToRelative(-0.08f, 0f, -0.23f, 0.03f, -0.46f, 0.26f)
                curveToRelative(-0.24f, 0.24f, -0.5f, 0.63f, -0.74f, 1.18f)
                arcTo(11.58f, 11.58f, 0f, false, false, 8f, 9.5f)
                horizontalLineTo(12f)
                arcToRelative(11.58f, 11.58f, 0f, false, false, -0.79f, -4.06f)
                curveToRelative(-0.24f, -0.55f, -0.5f, -0.94f, -0.74f, -1.18f)
                curveToRelative(-0.23f, -0.23f, -0.38f, -0.26f, -0.46f, -0.26f)
                close()
                moveToRelative(1.7f, 0.25f)
                curveToRelative(0.73f, 1.17f, 1.23f, 3.07f, 1.3f, 5.25f)
                horizontalLineToRelative(2.98f)
                arcToRelative(6f, 6f, 0f, false, false, -4.27f, -5.25f)
                close()
            }
        }.build()
        return _GlobeStand20!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStand20: ImageVector? = null
