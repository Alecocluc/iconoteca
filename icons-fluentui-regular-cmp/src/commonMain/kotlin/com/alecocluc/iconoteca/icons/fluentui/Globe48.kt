package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Globe48: ImageVector
    get() {
        if (_Globe48 != null) {
            return _Globe48!!
        }
        _Globe48 = ImageVector.Builder(
            name = "Globe48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
                moveToRelative(0f, 37.5f)
                curveToRelative(1.3f, 0f, 3.16f, -1.12f, 4.84f, -4.48f)
                curveToRelative(0.64f, -1.3f, 1.2f, -2.82f, 1.64f, -4.52f)
                horizontalLineTo(17.52f)
                curveToRelative(0.44f, 1.7f, 1f, 3.23f, 1.64f, 4.52f)
                curveToRelative(1.68f, 3.36f, 3.54f, 4.48f, 4.84f, 4.48f)
                close()
                moveTo(17f, 30f)
                horizontalLineToRelative(14f)
                arcToRelative(36.06f, 36.06f, 0f, false, false, 0.09f, -11.5f)
                horizontalLineTo(16.91f)
                arcToRelative(36.32f, 36.32f, 0f, false, false, 0.08f, 11.5f)
                close()
                moveToRelative(16.05f, 2.5f)
                arcToRelative(22.33f, 22.33f, 0f, false, true, -3.46f, 8.09f)
                arcToRelative(17.55f, 17.55f, 0f, false, false, 9.71f, -8.09f)
                horizontalLineToRelative(-6.25f)
                close()
                moveToRelative(7.4f, -2.5f)
                arcToRelative(17.47f, 17.47f, 0f, false, false, 0.17f, -11.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(39.02f, 39.02f, 0f, false, true, -0.08f, 11.5f)
                horizontalLineToRelative(6.9f)
                close()
                moveToRelative(-26f, 0f)
                arcToRelative(38.8f, 38.8f, 0f, false, true, -0.07f, -11.5f)
                horizontalLineToRelative(-7f)
                arcTo(17.48f, 17.48f, 0f, false, false, 7.56f, 30f)
                horizontalLineToRelative(6.9f)
                close()
                moveTo(8.7f, 32.5f)
                arcToRelative(17.55f, 17.55f, 0f, false, false, 9.71f, 8.09f)
                curveToRelative(-1.49f, -2.01f, -2.7f, -4.8f, -3.46f, -8.09f)
                horizontalLineTo(8.7f)
                close()
                moveTo(17.4f, 16f)
                horizontalLineToRelative(13.2f)
                curveToRelative(-0.45f, -1.9f, -1.05f, -3.6f, -1.77f, -5.02f)
                curveTo(27.16f, 7.62f, 25.3f, 6.5f, 24f, 6.5f)
                curveToRelative(-1.3f, 0f, -3.16f, 1.12f, -4.84f, 4.48f)
                arcTo(23.43f, 23.43f, 0f, false, false, 17.4f, 16f)
                close()
                moveToRelative(15.77f, 0f)
                horizontalLineToRelative(6.4f)
                arcToRelative(17.55f, 17.55f, 0f, false, false, -9.98f, -8.59f)
                curveToRelative(1.56f, 2.11f, 2.81f, 5.1f, 3.58f, 8.59f)
                close()
                moveTo(18.4f, 7.41f)
                arcTo(17.55f, 17.55f, 0f, false, false, 8.43f, 16f)
                horizontalLineToRelative(6.4f)
                curveToRelative(0.77f, -3.5f, 2.02f, -6.48f, 3.58f, -8.59f)
                close()
            }
        }.build()
        return _Globe48!!
    }

@Suppress("ObjectPropertyName")
private var _Globe48: ImageVector? = null
