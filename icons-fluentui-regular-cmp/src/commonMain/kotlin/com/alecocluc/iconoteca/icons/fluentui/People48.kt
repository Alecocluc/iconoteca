package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.People48: ImageVector
    get() {
        if (_People48 != null) {
            return _People48!!
        }
        _People48 = ImageVector.Builder(
            name = "People48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 16f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveTo(16f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(14.5f, 10f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 27f)
                curveToRelative(-2.18f, 0f, -3.92f, -0.35f, -5.32f, -0.92f)
                arcToRelative(10.96f, 10.96f, 0f, false, false, 1.35f, -2.16f)
                curveToRelative(1.02f, 0.35f, 2.32f, 0.58f, 3.97f, 0.58f)
                curveToRelative(4.27f, 0f, 6.17f, -1.53f, 7.06f, -2.83f)
                arcToRelative(5.55f, 5.55f, 0f, false, false, 0.94f, -2.68f)
                verticalLineToRelative(-0.24f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-9.89f)
                curveToRelative(-0.2f, -0.94f, -0.64f, -1.8f, -1.25f, -2.5f)
                horizontalLineToRelative(11.14f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(31.05f)
                arcToRelative(3.66f, 3.66f, 0f, false, true, -0.02f, 0.36f)
                curveToRelative(-0.03f, 0.23f, -0.07f, 0.55f, -0.16f, 0.92f)
                arcToRelative(8.05f, 8.05f, 0f, false, true, -1.2f, 2.75f)
                curveTo(41.7f, 37.16f, 38.97f, 39f, 34f, 39f)
                close()
                moveTo(6.75f, 27f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 30.75f)
                verticalLineToRelative(1.3f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, 0.03f, 0.42f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, 1.7f, 4.16f)
                curveTo(6.47f, 38.95f, 9.82f, 41f, 16f, 41f)
                curveToRelative(6.18f, 0f, 9.52f, -2.05f, 11.28f, -4.37f)
                arcTo(8.69f, 8.69f, 0f, false, false, 29f, 32.05f)
                verticalLineToRelative(-1.3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 27f)
                horizontalLineTo(6.75f)
                close()
                moveTo(5.5f, 32.02f)
                verticalLineToRelative(-1.27f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(18.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(1.27f)
                arcToRelative(5.19f, 5.19f, 0f, false, true, -0.14f, 0.88f)
                curveToRelative(-0.16f, 0.6f, -0.46f, 1.41f, -1.07f, 2.22f)
                curveToRelative(-1.19f, 1.56f, -3.71f, 3.38f, -9.29f, 3.38f)
                curveToRelative(-5.57f, 0f, -8.1f, -1.82f, -9.29f, -3.38f)
                arcToRelative(6.19f, 6.19f, 0f, false, true, -1.2f, -3.1f)
                close()
            }
        }.build()
        return _People48!!
    }

@Suppress("ObjectPropertyName")
private var _People48: ImageVector? = null
