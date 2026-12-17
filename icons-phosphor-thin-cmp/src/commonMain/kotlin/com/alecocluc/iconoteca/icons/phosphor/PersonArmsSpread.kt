package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PersonArmsSpread: ImageVector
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
            ) {
                moveTo(128f, 68f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 68f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 20f)
                close()
                moveToRelative(99.6f, 68.57f)
                arcTo(15.7f, 15.7f, 0f, false, false, 212f, 76f)
                horizontalLineTo(44f)
                arcToRelative(16f, 16f, 0f, false, false, -6.7f, 30.52f)
                lineToRelative(0.06f, 0f)
                lineToRelative(53.89f, 23.73f)
                lineToRelative(-21.92f, 83.3f)
                arcToRelative(16f, 16f, 0f, false, false, 7.9f, 20.91f)
                arcTo(15.82f, 15.82f, 0f, false, false, 84f, 236f)
                arcToRelative(16f, 16f, 0f, false, false, 14.42f, -9.07f)
                lineTo(128f, 176f)
                lineToRelative(29.58f, 51f)
                arcToRelative(16f, 16f, 0f, false, false, 29.07f, -13.35f)
                lineToRelative(-21.92f, -83.3f)
                lineToRelative(54f, -23.76f)
                arcTo(15.69f, 15.69f, 0f, false, false, 227.6f, 88.57f)
                close()
                moveTo(215.39f, 99.23f)
                lineToRelative(-57f, 25.11f)
                arcToRelative(4f, 4f, 0f, false, false, -2.26f, 4.68f)
                lineTo(179f, 215.94f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 0.24f, 0.67f)
                arcToRelative(8f, 8f, 0f, false, true, -3.87f, 10.63f)
                arcToRelative(8f, 8f, 0f, false, true, -10.63f, -3.87f)
                arcToRelative(3f, 3f, 0f, false, false, -0.16f, -0.31f)
                lineTo(131.46f, 166f)
                arcToRelative(4f, 4f, 0f, false, false, -6.92f, 0f)
                lineTo(91.42f, 223.06f)
                arcToRelative(3f, 3f, 0f, false, false, -0.16f, 0.31f)
                arcToRelative(8f, 8f, 0f, true, true, -14.5f, -6.76f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 0.24f, -0.67f)
                lineTo(99.87f, 129f)
                arcToRelative(4f, 4f, 0f, false, false, -2.26f, -4.68f)
                lineToRelative(-57f, -25.09f)
                arcTo(8f, 8f, 0f, false, true, 44f, 84f)
                horizontalLineTo(212f)
                arcToRelative(8f, 8f, 0f, false, true, 3.41f, 15.23f)
                close()
            }
        }.build()
        return _PersonArmsSpread!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArmsSpread: ImageVector? = null
