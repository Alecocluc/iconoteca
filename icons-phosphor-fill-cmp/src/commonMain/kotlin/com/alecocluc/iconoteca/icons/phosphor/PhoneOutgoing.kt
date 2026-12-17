package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PhoneOutgoing: ImageVector
    get() {
        if (_PhoneOutgoing != null) {
            return _PhoneOutgoing!!
        }
        _PhoneOutgoing = ImageVector.Builder(
            name = "PhoneOutgoing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(154.34f, 101.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineTo(188.69f, 56f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(67.31f)
                lineToRelative(-34.34f, 34.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveToRelative(68f, 56.8f)
                lineToRelative(-47.11f, -21.11f)
                lineToRelative(-0.13f, -0.06f)
                arcToRelative(16f, 16f, 0f, false, false, -15.17f, 1.4f)
                arcToRelative(8.12f, 8.12f, 0f, false, false, -0.75f, 0.56f)
                lineTo(134.87f, 160f)
                curveToRelative(-15.42f, -7.49f, -31.34f, -23.29f, -38.83f, -38.51f)
                lineToRelative(20.78f, -24.71f)
                curveToRelative(0.2f, -0.25f, 0.39f, -0.5f, 0.57f, -0.77f)
                arcToRelative(16f, 16f, 0f, false, false, 1.32f, -15.06f)
                lineToRelative(0f, -0.12f)
                lineTo(97.54f, 33.64f)
                arcToRelative(16f, 16f, 0f, false, false, -16.62f, -9.52f)
                arcTo(56.26f, 56.26f, 0f, false, false, 32f, 80f)
                curveToRelative(0f, 79.4f, 64.6f, 144f, 144f, 144f)
                arcToRelative(56.26f, 56.26f, 0f, false, false, 55.88f, -48.92f)
                arcTo(16f, 16f, 0f, false, false, 222.37f, 158.46f)
                close()
            }
        }.build()
        return _PhoneOutgoing!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneOutgoing: ImageVector? = null
