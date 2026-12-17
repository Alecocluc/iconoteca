package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Elementary: ImageVector
    get() {
        if (_Elementary != null) {
            return _Elementary!!
        }
        _Elementary = ImageVector.Builder(
            name = "Elementary",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(11f, 11f, 0f, false, true, 10.59f, 8.01f)
                arcToRelative(19.09f, 19.09f, 0f, false, true, -4.66f, 6.08f)
                curveToRelative(-0.94f, 0.81f, -1.96f, 1.53f, -3.08f, 2.04f)
                curveToRelative(-1.13f, 0.5f, -2.37f, 0.8f, -3.6f, 0.72f)
                arcToRelative(6.23f, 6.23f, 0f, false, true, -2.66f, -0.76f)
                arcToRelative(20.02f, 20.02f, 0f, false, false, 5.68f, -4.58f)
                arcToRelative(9.97f, 9.97f, 0f, false, false, 2.31f, -4.17f)
                curveToRelative(0.18f, -0.79f, 0.2f, -1.6f, 0.04f, -2.4f)
                arcToRelative(4.42f, 4.42f, 0f, false, false, -1.08f, -2.11f)
                arcToRelative(4.33f, 4.33f, 0f, false, false, -2f, -1.19f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -2.33f, -0.08f)
                arcTo(7.8f, 7.8f, 0f, false, false, 7.2f, 4.85f)
                arcToRelative(9.77f, 9.77f, 0f, false, false, -2.94f, 7.49f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, 1.95f, 4.59f)
                arcToRelative(18f, 18f, 0f, false, true, -3.56f, 0.85f)
                arcTo(11f, 11f, 0f, false, true, 12f, 1f)
                close()
                moveToRelative(0.07f, 2.22f)
                curveToRelative(0.77f, 0f, 1.55f, 0.24f, 2.17f, 0.7f)
                curveToRelative(0.55f, 0.42f, 0.97f, 1.02f, 1.2f, 1.68f)
                curveToRelative(0.23f, 0.65f, 0.3f, 1.37f, 0.21f, 2.06f)
                arcToRelative(7.85f, 7.85f, 0f, false, true, -1.7f, 3.76f)
                arcToRelative(16.22f, 16.22f, 0f, false, true, -6.37f, 4.96f)
                curveToRelative(-0.48f, -0.42f, -0.9f, -0.92f, -1.2f, -1.48f)
                arcToRelative(6.61f, 6.61f, 0f, false, true, -0.75f, -3.87f)
                curveToRelative(0.12f, -1.32f, 0.58f, -2.6f, 1.2f, -3.79f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, 3.02f, -3.42f)
                curveToRelative(0.68f, -0.37f, 1.45f, -0.6f, 2.22f, -0.6f)
                close()
                moveToRelative(10.83f, 7.3f)
                arcTo(11f, 11f, 0f, false, true, 3.52f, 19f)
                arcToRelative(19.8f, 19.8f, 0f, false, false, 3.63f, -1.2f)
                curveToRelative(0.51f, 0.4f, 1.08f, 0.71f, 1.67f, 0.94f)
                arcToRelative(8f, 8f, 0f, false, false, 5.44f, -0.04f)
                arcToRelative(13.3f, 13.3f, 0f, false, false, 4.64f, -2.95f)
                arcToRelative(20f, 20f, 0f, false, false, 4f, -5.22f)
                close()
            }
        }.build()
        return _Elementary!!
    }

@Suppress("ObjectPropertyName")
private var _Elementary: ImageVector? = null
