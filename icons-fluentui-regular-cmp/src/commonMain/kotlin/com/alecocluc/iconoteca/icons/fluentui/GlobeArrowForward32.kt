package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeArrowForward32: ImageVector
    get() {
        if (_GlobeArrowForward32 != null) {
            return _GlobeArrowForward32!!
        }
        _GlobeArrowForward32 = ImageVector.Builder(
            name = "GlobeArrowForward32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 30f)
                curveToRelative(0.43f, 0f, 0.85f, -0.02f, 1.27f, -0.06f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -1.8f, -2.02f)
                curveToRelative(-0.92f, -0.28f, -1.93f, -1.25f, -2.8f, -3.15f)
                curveToRelative(-0.38f, -0.8f, -0.7f, -1.74f, -0.96f, -2.77f)
                horizontalLineToRelative(2.34f)
                curveToRelative(0.08f, -0.7f, 0.24f, -1.36f, 0.46f, -2f)
                horizontalLineToRelative(-3.2f)
                arcToRelative(26.13f, 26.13f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(9.39f)
                curveToRelative(0.11f, 0.72f, 0.2f, 1.46f, 0.24f, 2.24f)
                curveToRelative(0.64f, -0.15f, 1.3f, -0.23f, 2f, -0.24f)
                curveToRelative(-0.06f, -0.68f, -0.13f, -1.35f, -0.22f, -2f)
                horizontalLineToRelative(4.6f)
                curveToRelative(0.39f, 1.1f, 0.62f, 2.28f, 0.67f, 3.5f)
                curveToRelative(0.73f, 0.5f, 1.4f, 1.1f, 1.95f, 1.77f)
                arcTo(14f, 14f, 0f, true, false, 16f, 30f)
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
                moveTo(20.26f, 4.78f)
                curveToRelative(2.6f, 0.98f, 4.76f, 2.84f, 6.13f, 5.22f)
                horizontalLineToRelative(-4.04f)
                curveToRelative(-0.3f, -1.33f, -0.71f, -2.55f, -1.2f, -3.61f)
                curveToRelative(-0.26f, -0.57f, -0.56f, -1.11f, -0.89f, -1.61f)
                close()
                moveTo(23f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveToRelative(1.22f, -10.22f)
                lineToRelative(1.22f, 1.22f)
                horizontalLineToRelative(-2.69f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22.75f, 23f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                close()
            }
        }.build()
        return _GlobeArrowForward32!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeArrowForward32: ImageVector? = null
