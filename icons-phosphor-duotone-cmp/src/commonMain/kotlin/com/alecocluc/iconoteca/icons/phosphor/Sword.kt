package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sword: ImageVector
    get() {
        if (_Sword != null) {
            return _Sword!!
        }
        _Sword = ImageVector.Builder(
            name = "Sword",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(141.66f, 201f)
                lineTo(129f, 213.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(92f, 188f)
                lineTo(58.35f, 221.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(34.34f, 209f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.31f)
                lineTo(68f, 164f)
                lineTo(42.34f, 138.36f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineTo(55f, 114.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(75.3f, 75.3f)
                arcTo(8f, 8f, 0f, false, true, 141.66f, 201f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 32f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -6.34f, 3.12f)
                lineToRelative(-64f, 83.21f)
                lineTo(72f, 108.69f)
                arcToRelative(16f, 16f, 0f, false, false, -22.64f, 0f)
                lineToRelative(-12.69f, 12.7f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.63f)
                lineToRelative(20f, 20f)
                lineToRelative(-28f, 28f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.63f)
                lineToRelative(12.69f, 12.68f)
                arcToRelative(16f, 16f, 0f, false, false, 22.62f, 0f)
                lineToRelative(28f, -28f)
                lineToRelative(20f, 20f)
                arcToRelative(16f, 16f, 0f, false, false, 22.64f, 0f)
                lineToRelative(12.69f, -12.7f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.63f)
                lineToRelative(-9.64f, -9.64f)
                lineToRelative(83.21f, -64f)
                arcTo(8f, 8f, 0f, false, false, 224f, 104f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 216f, 32f)
                close()
                moveTo(52.69f, 216f)
                lineTo(40f, 203.32f)
                lineToRelative(28f, -28f)
                lineTo(80.68f, 188f)
                close()
                moveToRelative(70.61f, -8f)
                lineTo(48f, 132.71f)
                lineTo(60.7f, 120f)
                lineTo(136f, 195.31f)
                close()
                moveTo(208f, 100.06f)
                lineToRelative(-81.74f, 62.88f)
                lineTo(115.32f, 152f)
                lineToRelative(50.34f, -50.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.31f)
                lineTo(104f, 140.68f)
                lineTo(93.07f, 129.74f)
                lineTo(155.94f, 48f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _Sword!!
    }

@Suppress("ObjectPropertyName")
private var _Sword: ImageVector? = null
