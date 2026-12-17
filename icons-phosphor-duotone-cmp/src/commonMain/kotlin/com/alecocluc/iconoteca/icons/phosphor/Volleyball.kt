package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Volleyball: ImageVector
    get() {
        if (_Volleyball != null) {
            return _Volleyball!!
        }
        _Volleyball = ImageVector.Builder(
            name = "Volleyball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216.25f, 165.8f)
                arcTo(96f, 96f, 0f, false, true, 80f, 211.15f)
                horizontalLineToRelative(0f)
                arcToRelative(95.75f, 95.75f, 0f, false, true, -28.86f, -25.58f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, false, true, 105.47f, 89f)
                lineTo(80f, 44.86f)
                arcToRelative(95.55f, 95.55f, 0f, false, true, 36.58f, -12.2f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, false, true, 173.06f, 128f)
                horizontalLineTo(128f)
                lineToRelative(-22.53f, 39f)
                arcToRelative(96f, 96f, 0f, false, false, 110.78f, -1.22f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(81.74f, 136.58f)
                arcToRelative(88f, 88f, 0f, false, true, -93.49f, 3.78f)
                lineTo(132.62f, 136f)
                horizontalLineToRelative(83f)
                arcTo(87.16f, 87.16f, 0f, false, true, 209.74f, 160.58f)
                close()
                moveTo(91.12f, 48.11f)
                arcToRelative(87.57f, 87.57f, 0f, false, true, 24.22f, -7.2f)
                arcToRelative(88f, 88f, 0f, false, true, 50f, 79.09f)
                horizontalLineTo(132.62f)
                close()
                moveTo(215.63f, 120f)
                horizontalLineTo(181.37f)
                arcToRelative(104.18f, 104.18f, 0f, false, false, -35.78f, -78.23f)
                arcTo(88.18f, 88.18f, 0f, false, true, 215.63f, 120f)
                close()
                moveTo(77.27f, 56.13f)
                lineTo(94.39f, 85.78f)
                arcToRelative(104.14f, 104.14f, 0f, false, false, -49.86f, 70.09f)
                arcTo(87.95f, 87.95f, 0f, false, true, 77.27f, 56.13f)
                close()
                moveTo(58.9f, 182.43f)
                arcToRelative(88f, 88f, 0f, false, true, 43.49f, -82.79f)
                lineTo(118.76f, 128f)
                lineTo(77.27f, 199.87f)
                arcTo(88.62f, 88.62f, 0f, false, true, 58.9f, 182.43f)
                close()
                moveTo(128f, 216f)
                arcToRelative(87.5f, 87.5f, 0f, false, true, -36.88f, -8.11f)
                lineToRelative(17.13f, -29.67f)
                arcToRelative(104.23f, 104.23f, 0f, false, false, 85.53f, 8.17f)
                arcTo(87.81f, 87.81f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _Volleyball!!
    }

@Suppress("ObjectPropertyName")
private var _Volleyball: ImageVector? = null
