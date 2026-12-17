package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.PlayCard: ImageVector
    get() {
        if (_PlayCard != null) {
            return _PlayCard!!
        }
        _PlayCard = ImageVector.Builder(
            name = "PlayCard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2f)
                arcToRelative(2.995f, 2.995f, 0f, false, true, 2.995f, 2.898f)
                quadToRelative(0.005f, 0.05f, 0.005f, 0.102f)
                verticalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-10f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveToRelative(-0.99f, 15f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                moveToRelative(-3.21f, -9.6f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, 0f)
                lineToRelative(-3f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.2f)
                lineToRelative(2.988f, 3.984f)
                lineToRelative(0.012f, 0.016f)
                quadToRelative(0.007f, 0.01f, 0.017f, 0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.077f, 0.086f)
                lineToRelative(0.016f, 0.018f)
                lineToRelative(0.018f, 0.016f)
                quadToRelative(0.025f, 0.024f, 0.052f, 0.043f)
                lineToRelative(0.025f, 0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.084f, 0.056f)
                lineToRelative(0.056f, 0.03f)
                quadToRelative(0.016f, 0.01f, 0.033f, 0.018f)
                lineToRelative(0.043f, 0.017f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, 0.074f, 0.028f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.305f, 0.047f)
                horizontalLineToRelative(0.047f)
                arcToRelative(1f, 1f, 0f, false, false, 0.095f, -0.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.163f, -0.037f)
                lineToRelative(0.025f, -0.008f)
                lineToRelative(0.049f, -0.02f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.076f, -0.034f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.08f, -0.046f)
                arcToRelative(1f, 1f, 0f, false, false, 0.085f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.086f, -0.078f)
                lineToRelative(0.018f, -0.016f)
                lineToRelative(0.016f, -0.018f)
                lineToRelative(0.043f, -0.052f)
                lineToRelative(0.017f, -0.02f)
                lineToRelative(0.009f, -0.012f)
                lineToRelative(2.991f, -3.988f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.2f)
                close()
                moveToRelative(-4.79f, -2.4f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
            }
        }.build()
        return _PlayCard!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCard: ImageVector? = null
