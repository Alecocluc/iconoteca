package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CassetteTape: ImageVector
    get() {
        if (_CassetteTape != null) {
            return _CassetteTape!!
        }
        _CassetteTape = ImageVector.Builder(
            name = "CassetteTape",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 52f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 224f, 52f)
                close()
                moveTo(72f, 196f)
                lineToRelative(16.8f, -22.4f)
                arcTo(4f, 4f, 0f, false, true, 92f, 172f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, true, 3.2f, 1.6f)
                lineTo(184f, 196f)
                close()
                moveToRelative(156f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(194f)
                lineToRelative(-20.4f, -27.2f)
                arcTo(12f, 12f, 0f, false, false, 164f, 164f)
                horizontalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, -9.6f, 4.8f)
                lineTo(62f, 196f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(176f, 84f)
                horizontalLineTo(80f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 56f)
                horizontalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
                moveTo(60f, 112f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 60f, 112f)
                close()
                moveToRelative(39.57f, 20f)
                arcToRelative(27.94f, 27.94f, 0f, false, false, 0f, -40f)
                horizontalLineToRelative(56.86f)
                arcToRelative(27.94f, 27.94f, 0f, false, false, 0f, 40f)
                close()
                moveTo(176f, 132f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 176f, 132f)
                close()
            }
        }.build()
        return _CassetteTape!!
    }

@Suppress("ObjectPropertyName")
private var _CassetteTape: ImageVector? = null
