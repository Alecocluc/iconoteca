package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Audiotechnica: ImageVector
    get() {
        if (_Audiotechnica != null) {
            return _Audiotechnica!!
        }
        _Audiotechnica = ImageVector.Builder(
            name = "Audiotechnica",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(11.992f, 11.992f, 0f, false, false, 0.015f, 11.985f)
                arcTo(12.019f, 12.019f, 0f, false, false, 12f, 24f)
                arcToRelative(12.019f, 12.019f, 0f, false, false, 11.985f, -12.015f)
                arcTo(11.992f, 11.992f, 0f, false, false, 12.004f, 0f)
                close()
                moveToRelative(0f, 0.903f)
                arcToRelative(11.078f, 11.078f, 0f, false, true, 11.085f, 11.078f)
                curveToRelative(0f, 6.123f, -4.958f, 11.112f, -11.085f, 11.112f)
                arcTo(11.104f, 11.104f, 0f, false, true, 0.922f, 11.985f)
                arcTo(11.078f, 11.078f, 0f, false, true, 11.996f, 0.907f)
                close()
                moveToRelative(0.087f, 1.16f)
                lineToRelative(-0.43f, 1.252f)
                lineToRelative(-5.674f, 16.063f)
                lineToRelative(-0.204f, 0.604f)
                horizontalLineToRelative(12.654f)
                lineToRelative(-0.23f, -0.604f)
                lineTo(12.524f, 3.31f)
                close()
                moveToRelative(0f, 2.797f)
                lineToRelative(2.007f, 5.643f)
                lineToRelative(-3.024f, 8.553f)
                horizontalLineTo(7.056f)
                close()
                moveToRelative(2.502f, 7.038f)
                lineToRelative(2.532f, 7.155f)
                horizontalLineToRelative(-5.09f)
                close()
            }
        }.build()
        return _Audiotechnica!!
    }

@Suppress("ObjectPropertyName")
private var _Audiotechnica: ImageVector? = null
