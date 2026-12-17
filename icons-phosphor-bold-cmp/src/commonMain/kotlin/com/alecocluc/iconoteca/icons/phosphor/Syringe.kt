package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Syringe: ImageVector
    get() {
        if (_Syringe != null) {
            return _Syringe!!
        }
        _Syringe = ImageVector.Builder(
            name = "Syringe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 63.51f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(191f, 48f)
                lineTo(168f, 71f)
                lineTo(136.49f, 39.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineTo(123f, 60f)
                lineTo(41.86f, 141.17f)
                arcTo(19.86f, 19.86f, 0f, false, false, 36f, 155.31f)
                verticalLineTo(203f)
                lineTo(15.51f, 223.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(53f, 220f)
                horizontalLineToRelative(47.72f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 14.14f, -5.86f)
                lineTo(196f, 133f)
                lineToRelative(3.51f, 3.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(185f, 88f)
                lineToRelative(23f, -23f)
                lineToRelative(15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                close()
                moveTo(99f, 196f)
                horizontalLineTo(60f)
                verticalLineTo(157f)
                lineToRelative(14f, -14f)
                lineToRelative(17.51f, 17.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(91f, 126f)
                lineToRelative(11f, -11f)
                lineToRelative(17.51f, 17.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(119f, 98f)
                lineToRelative(21f, -21f)
                lineToRelative(39f, 39f)
                close()
            }
        }.build()
        return _Syringe!!
    }

@Suppress("ObjectPropertyName")
private var _Syringe: ImageVector? = null
