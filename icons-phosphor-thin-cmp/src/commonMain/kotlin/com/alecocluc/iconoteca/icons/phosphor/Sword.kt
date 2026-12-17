package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Sword: ImageVector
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
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -3.17f, 1.56f)
                lineTo(82.05f, 124.38f)
                lineTo(69.19f, 111.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(39.52f, 124.21f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineTo(62.34f, 164f)
                lineTo(31.52f, 194.83f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineTo(44.2f, 224.49f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineTo(92f, 193.67f)
                lineToRelative(22.81f, 22.82f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(12.69f, -12.7f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineTo(131.62f, 174f)
                lineToRelative(86.82f, -66.79f)
                arcTo(4f, 4f, 0f, false, false, 220f, 104f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 216f, 36f)
                close()
                moveTo(55.52f, 218.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(37.17f, 206.15f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineTo(68f, 169.67f)
                lineTo(86.34f, 188f)
                close()
                moveToRelative(83.31f, -26.36f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.67f)
                lineToRelative(-12.7f, 12.69f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-75.3f, -75.3f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(12.7f, -12.69f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
                moveTo(212f, 102f)
                lineToRelative(-86.08f, 66.22f)
                lineTo(109.66f, 152f)
                lineToRelative(53.17f, -53.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(104f, 146.34f)
                lineTo(87.75f, 130.08f)
                lineTo(154f, 44f)
                horizontalLineToRelative(58f)
                close()
            }
        }.build()
        return _Sword!!
    }

@Suppress("ObjectPropertyName")
private var _Sword: ImageVector? = null
