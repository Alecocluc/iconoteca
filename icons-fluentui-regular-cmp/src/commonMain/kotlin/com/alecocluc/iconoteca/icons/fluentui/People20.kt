package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.People20: ImageVector
    get() {
        if (_People20 != null) {
            return _People20!!
        }
        _People20 = ImageVector.Builder(
            name = "People20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
                moveTo(6.75f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
                moveToRelative(5.69f, 11.65f)
                curveToRelative(0.53f, 0.21f, 1.21f, 0.35f, 2.06f, 0.35f)
                curveToRelative(1.88f, 0f, 2.92f, -0.67f, 3.47f, -1.43f)
                arcToRelative(2.92f, 2.92f, 0f, false, false, 0.53f, -1.5f)
                verticalLineToRelative(-0.07f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4.63f)
                curveToRelative(0.24f, 0.29f, 0.42f, 0.63f, 0.53f, 1f)
                horizontalLineTo(17f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.1f)
                lineToRelative(-0.04f, 0.22f)
                curveToRelative(-0.04f, 0.18f, -0.13f, 0.42f, -0.3f, 0.66f)
                curveToRelative(-0.33f, 0.46f, -1.04f, 1.02f, -2.66f, 1.02f)
                curveToRelative(-0.73f, 0f, -1.28f, -0.11f, -1.69f, -0.28f)
                curveToRelative(-0.08f, 0.28f, -0.2f, 0.6f, -0.37f, 0.93f)
                close()
                moveTo(1.5f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(13.08f)
                arcToRelative(1.43f, 1.43f, 0f, false, true, -0.01f, 0.18f)
                arcToRelative(3.95f, 3.95f, 0f, false, true, -0.67f, 1.8f)
                curveTo(10.62f, 16.09f, 9.26f, 17f, 6.75f, 17f)
                curveToRelative(-2.51f, 0f, -3.87f, -0.92f, -4.57f, -1.93f)
                arcToRelative(3.95f, 3.95f, 0f, false, true, -0.68f, -1.99f)
                verticalLineTo(13f)
                close()
                moveToRelative(1f, 0.06f)
                verticalLineToRelative(0.1f)
                lineToRelative(0.06f, 0.33f)
                curveToRelative(0.07f, 0.27f, 0.2f, 0.64f, 0.45f, 1f)
                curveTo(3.49f, 15.2f, 4.5f, 16f, 6.75f, 16f)
                reflectiveCurveToRelative(3.26f, -0.8f, 3.74f, -1.5f)
                arcToRelative(2.95f, 2.95f, 0f, false, false, 0.5f, -1.42f)
                lineToRelative(0.01f, -0.02f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.06f)
                close()
                moveTo(13f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(14.5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _People20!!
    }

@Suppress("ObjectPropertyName")
private var _People20: ImageVector? = null
