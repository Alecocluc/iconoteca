package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PersonArmsSpread: ImageVector
    get() {
        if (_PersonArmsSpread != null) {
            return _PersonArmsSpread!!
        }
        _PersonArmsSpread = ImageVector.Builder(
            name = "PersonArmsSpread",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 40f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 104f, 40f)
                close()
                moveTo(212f, 80f)
                horizontalLineTo(44f)
                curveToRelative(-12.87f, 0f, -16.71f, 17.5f, -5f, 22.9f)
                lineTo(96f, 128f)
                lineTo(73.13f, 214.93f)
                arcToRelative(12f, 12f, 0f, false, false, 21.75f, 10.14f)
                lineTo(128f, 168f)
                lineToRelative(33.12f, 57.07f)
                arcToRelative(12f, 12f, 0f, false, false, 21.75f, -10.14f)
                lineTo(160f, 128f)
                lineToRelative(57f, -25.1f)
                curveTo(228.69f, 97.5f, 224.85f, 80f, 212f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 40f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 160f, 40f)
                close()
                moveTo(128f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 56f)
                close()
                moveTo(231.5f, 87.71f)
                arcTo(19.62f, 19.62f, 0f, false, false, 212f, 72f)
                horizontalLineTo(44f)
                arcToRelative(20f, 20f, 0f, false, false, -8.38f, 38.16f)
                lineToRelative(0.13f, 0.06f)
                lineToRelative(50.75f, 22.35f)
                lineToRelative(-21f, 79.72f)
                arcTo(20f, 20f, 0f, false, false, 102f, 228.82f)
                lineToRelative(26f, -44.88f)
                lineToRelative(26f, 44.88f)
                arcToRelative(20f, 20f, 0f, false, false, 36.4f, -16.53f)
                lineToRelative(-21f, -79.72f)
                lineToRelative(50.75f, -22.35f)
                lineToRelative(0.13f, -0.06f)
                arcTo(19.63f, 19.63f, 0f, false, false, 231.5f, 87.71f)
                close()
                moveToRelative(-17.8f, 7.9f)
                lineToRelative(-56.93f, 25.07f)
                arcToRelative(8f, 8f, 0f, false, false, -4.51f, 9.36f)
                lineTo(175.13f, 217f)
                arcToRelative(7f, 7f, 0f, false, false, 0.49f, 1.35f)
                arcToRelative(4f, 4f, 0f, true, true, -7.25f, 3.38f)
                curveToRelative(-0.11f, -0.22f, -0.22f, -0.43f, -0.34f, -0.63f)
                lineTo(134.92f, 164f)
                arcToRelative(8f, 8f, 0f, false, false, -13.84f, 0f)
                lineTo(88f, 221.06f)
                curveToRelative(-0.12f, 0.2f, -0.23f, 0.41f, -0.34f, 0.63f)
                arcToRelative(4f, 4f, 0f, true, true, -7.25f, -3.38f)
                arcToRelative(7f, 7f, 0f, false, false, 0.49f, -1.35f)
                lineTo(103.74f, 130f)
                arcToRelative(8f, 8f, 0f, false, false, -4.51f, -9.36f)
                lineTo(42.3f, 95.61f)
                arcTo(4f, 4f, 0f, false, true, 44f, 88f)
                horizontalLineTo(212f)
                arcToRelative(4f, 4f, 0f, false, true, 1.73f, 7.61f)
                close()
            }
        }.build()
        return _PersonArmsSpread!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArmsSpread: ImageVector? = null
