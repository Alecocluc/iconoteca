package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Globe32: ImageVector
    get() {
        if (_Globe32 != null) {
            return _Globe32!!
        }
        _Globe32 = ImageVector.Builder(
            name = "Globe32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 30f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, -28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 28f)
                close()
                moveToRelative(0f, -26f)
                curveToRelative(1.03f, 0f, 2.28f, 0.95f, 3.33f, 3.23f)
                curveToRelative(0.38f, 0.8f, 0.7f, 1.74f, 0.96f, 2.77f)
                horizontalLineToRelative(-8.58f)
                curveToRelative(0.26f, -1.03f, 0.58f, -1.96f, 0.96f, -2.77f)
                curveTo(13.72f, 4.95f, 14.97f, 4f, 16f, 4f)
                close()
                moveToRelative(-5.15f, 2.39f)
                curveToRelative(-0.49f, 1.06f, -0.9f, 2.28f, -1.2f, 3.61f)
                horizontalLineTo(5.6f)
                arcToRelative(12.04f, 12.04f, 0f, false, true, 6.13f, -5.22f)
                curveToRelative(-0.33f, 0.5f, -0.63f, 1.04f, -0.9f, 1.6f)
                close()
                moveTo(9.28f, 12f)
                arcToRelative(28.3f, 28.3f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(11.98f, 11.98f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(4.6f)
                close()
                moveToRelative(0.37f, 10f)
                curveToRelative(0.3f, 1.33f, 0.71f, 2.55f, 1.2f, 3.61f)
                curveToRelative(0.26f, 0.57f, 0.56f, 1.11f, 0.89f, 1.61f)
                arcTo(12.04f, 12.04f, 0f, false, true, 5.6f, 22f)
                horizontalLineToRelative(4.04f)
                close()
                moveToRelative(2.06f, 0f)
                horizontalLineToRelative(8.58f)
                arcToRelative(16.07f, 16.07f, 0f, false, true, -0.96f, 2.77f)
                curveTo(18.28f, 27.05f, 17.03f, 28f, 16f, 28f)
                curveToRelative(-1.03f, 0f, -2.28f, -0.95f, -3.33f, -3.23f)
                curveToRelative(-0.38f, -0.8f, -0.7f, -1.74f, -0.96f, -2.77f)
                close()
                moveToRelative(8.99f, -2f)
                horizontalLineToRelative(-9.4f)
                arcToRelative(26.13f, 26.13f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(9.4f)
                arcToRelative(26.13f, 26.13f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(1.65f, 2f)
                horizontalLineToRelative(4.04f)
                arcToRelative(12.04f, 12.04f, 0f, false, true, -6.13f, 5.22f)
                curveToRelative(0.33f, -0.5f, 0.63f, -1.04f, 0.9f, -1.6f)
                curveToRelative(0.48f, -1.07f, 0.89f, -2.29f, 1.2f, -3.62f)
                close()
                moveToRelative(4.97f, -2f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(28.3f, 28.3f, 0f, false, false, 0f, -8f)
                horizontalLineToRelative(4.6f)
                arcToRelative(11.98f, 11.98f, 0f, false, true, 0f, 8f)
                close()
                moveTo(20.26f, 4.78f)
                curveToRelative(2.6f, 0.98f, 4.76f, 2.84f, 6.13f, 5.22f)
                horizontalLineToRelative(-4.04f)
                curveToRelative(-0.3f, -1.33f, -0.71f, -2.55f, -1.2f, -3.61f)
                curveToRelative(-0.26f, -0.57f, -0.56f, -1.11f, -0.89f, -1.61f)
                close()
            }
        }.build()
        return _Globe32!!
    }

@Suppress("ObjectPropertyName")
private var _Globe32: ImageVector? = null
