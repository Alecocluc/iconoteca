package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Horse: ImageVector
    get() {
        if (_Horse != null) {
            return _Horse!!
        }
        _Horse = ImageVector.Builder(
            name = "Horse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 100f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 132f, 100f)
                close()
                moveToRelative(96f, 29.42f)
                arcTo(100.29f, 100.29f, 0f, false, true, 130f, 228f)
                lineToRelative(-2.09f, 0f)
                arcToRelative(99.37f, 99.37f, 0f, false, true, -66.6f, -25f)
                arcToRelative(4f, 4f, 0f, true, true, 5.34f, -6f)
                arcToRelative(89.08f, 89.08f, 0f, false, false, 24.09f, 15.39f)
                lineToRelative(31.35f, -43.11f)
                curveToRelative(-25.16f, -13f, -53.95f, -8.1f, -68.14f, -5.7f)
                arcToRelative(27.85f, 27.85f, 0f, false, true, -27.43f, -11.22f)
                curveToRelative(-0.05f, -0.07f, -0.1f, -0.14f, -0.14f, -0.21f)
                lineToRelative(-13.79f, -22f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -0.5f, -3f)
                arcToRelative(4f, 4f, 0f, false, true, 1.79f, -2.5f)
                lineTo(116f, 61.76f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(8f)
                arcTo(100f, 100f, 0f, false, true, 228f, 129.42f)
                close()
                moveToRelative(-34.48f, -66f)
                arcTo(91.35f, 91.35f, 0f, false, false, 128f, 36f)
                horizontalLineToRelative(-4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -1.9f, 3.41f)
                lineTo(21.53f, 129.29f)
                lineToRelative(11.58f, 18.52f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 19.52f, 7.91f)
                curveToRelative(15.68f, -2.66f, 48.08f, -8.13f, 76.39f, 8.25f)
                arcToRelative(44f, 44f, 0f, false, false, 43f, -44f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcTo(52.06f, 52.06f, 0f, false, true, 130.07f, 172f)
                lineToRelative(-31.56f, 43.4f)
                arcTo(94.54f, 94.54f, 0f, false, false, 129.86f, 220f)
                arcTo(92f, 92f, 0f, false, false, 193.51f, 63.4f)
                close()
            }
        }.build()
        return _Horse!!
    }

@Suppress("ObjectPropertyName")
private var _Horse: ImageVector? = null
