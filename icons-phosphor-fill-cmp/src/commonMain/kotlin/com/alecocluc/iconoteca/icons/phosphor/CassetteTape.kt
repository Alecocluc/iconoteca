package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CassetteTape: ImageVector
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
                moveTo(88f, 112f)
                arcTo(16f, 16f, 0f, true, true, 72f, 96f)
                arcTo(16f, 16f, 0f, false, true, 88f, 112f)
                close()
                moveTo(240f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 32f, 48f)
                horizontalLineTo(224f)
                arcTo(16f, 16f, 0f, false, true, 240f, 64f)
                close()
                moveTo(186f, 192f)
                lineToRelative(-15.6f, -20.8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 168f)
                horizontalLineTo(92f)
                arcToRelative(8f, 8f, 0f, false, false, -6.4f, 3.2f)
                lineTo(70f, 192f)
                close()
                moveToRelative(30f, -80f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                horizontalLineTo(72f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 64f)
                horizontalLineTo(184f)
                arcTo(32f, 32f, 0f, false, false, 216f, 112f)
                close()
                moveTo(99.7f, 96f)
                arcToRelative(31.92f, 31.92f, 0f, false, true, 0f, 32f)
                horizontalLineToRelative(56.6f)
                arcToRelative(31.92f, 31.92f, 0f, false, true, 0f, -32f)
                close()
                moveTo(184f, 96f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 184f, 96f)
                close()
            }
        }.build()
        return _CassetteTape!!
    }

@Suppress("ObjectPropertyName")
private var _CassetteTape: ImageVector? = null
