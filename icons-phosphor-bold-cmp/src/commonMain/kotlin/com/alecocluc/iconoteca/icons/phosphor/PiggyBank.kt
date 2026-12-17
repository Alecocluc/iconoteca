package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PiggyBank: ImageVector
    get() {
        if (_PiggyBank != null) {
            return _PiggyBank!!
        }
        _PiggyBank = ImageVector.Builder(
            name = "PiggyBank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 120f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 120f)
                close()
                moveTo(156f, 64f)
                horizontalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(100f, 48f)
                verticalLineToRelative(32f)
                arcToRelative(28f, 28f, 0f, false, true, -27.54f, 28f)
                lineTo(213.2f, 214.73f)
                arcTo(20f, 20f, 0f, false, true, 194.36f, 228f)
                horizontalLineTo(181.64f)
                arcToRelative(20f, 20f, 0f, false, true, -18.84f, -13.27f)
                lineToRelative(-1f, -2.73f)
                horizontalLineTo(110.17f)
                lineToRelative(-1f, 2.73f)
                arcTo(20f, 20f, 0f, false, true, 90.36f, 228f)
                horizontalLineTo(77.64f)
                arcTo(20f, 20f, 0f, false, true, 58.8f, 214.73f)
                lineTo(46.5f, 180.28f)
                arcTo(91.63f, 91.63f, 0f, false, true, 25.75f, 137.8f)
                arcTo(11.91f, 11.91f, 0f, false, false, 24f, 144f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(36.07f, 36.07f, 0f, false, true, 24.56f, -34.13f)
                arcTo(92.13f, 92.13f, 0f, false, true, 116f, 28f)
                horizontalLineTo(220f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(210f)
                arcToRelative(92f, 92f, 0f, false, true, 22.48f, 31.45f)
                lineToRelative(0.42f, 1f)
                arcTo(28.05f, 28.05f, 0f, false, true, 256f, 112f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-3.66f)
                arcToRelative(12f, 12f, 0f, false, true, -11.45f, -8.41f)
                arcTo(68f, 68f, 0f, false, false, 148f, 52f)
                horizontalLineTo(116f)
                arcTo(68f, 68f, 0f, false, false, 65.86f, 165.94f)
                arcTo(11.85f, 11.85f, 0f, false, true, 68.31f, 170f)
                lineToRelative(12.15f, 34f)
                horizontalLineToRelative(7.08f)
                lineToRelative(2.87f, -8f)
                arcToRelative(12f, 12f, 0f, false, true, 11.3f, -8f)
                horizontalLineToRelative(68.58f)
                arcToRelative(12f, 12f, 0f, false, true, 11.3f, 8f)
                lineToRelative(2.87f, 8f)
                horizontalLineToRelative(7.08f)
                lineToRelative(17.16f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 11.3f, -8f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _PiggyBank!!
    }

@Suppress("ObjectPropertyName")
private var _PiggyBank: ImageVector? = null
