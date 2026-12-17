package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Virus: ImageVector
    get() {
        if (_Virus != null) {
            return _Virus!!
        }
        _Virus = ImageVector.Builder(
            name = "Virus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 128f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 128f)
                close()
                moveToRelative(60f, -20f)
                arcToRelative(20f, 20f, 0f, true, false, 20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 168f, 108f)
                close()
                moveToRelative(-40f, 40f)
                arcToRelative(20f, 20f, 0f, true, false, 20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(124f, -20f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(227.28f)
                arcToRelative(99.62f, 99.62f, 0f, false, true, -20.62f, 49.69f)
                lineToRelative(9.83f, 9.82f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-9.82f, -9.83f)
                arcTo(99.62f, 99.62f, 0f, false, true, 140f, 227.28f)
                verticalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(227.28f)
                arcToRelative(99.62f, 99.62f, 0f, false, true, -49.69f, -20.62f)
                lineToRelative(-9.82f, 9.83f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(9.83f, -9.82f)
                arcTo(99.62f, 99.62f, 0f, false, true, 28.72f, 140f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(28.72f)
                arcTo(99.62f, 99.62f, 0f, false, true, 49.34f, 66.31f)
                lineToRelative(-9.83f, -9.82f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(9.82f, 9.83f)
                arcTo(99.62f, 99.62f, 0f, false, true, 116f, 28.72f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(28.72f)
                arcToRelative(99.62f, 99.62f, 0f, false, true, 49.69f, 20.62f)
                lineToRelative(9.82f, -9.83f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-9.83f, 9.82f)
                arcTo(99.62f, 99.62f, 0f, false, true, 227.28f, 116f)
                horizontalLineTo(240f)
                arcTo(12f, 12f, 0f, false, true, 252f, 128f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(76f, 76f, 0f, true, false, -76f, 76f)
                arcTo(76.08f, 76.08f, 0f, false, false, 204f, 128f)
                close()
            }
        }.build()
        return _Virus!!
    }

@Suppress("ObjectPropertyName")
private var _Virus: ImageVector? = null
