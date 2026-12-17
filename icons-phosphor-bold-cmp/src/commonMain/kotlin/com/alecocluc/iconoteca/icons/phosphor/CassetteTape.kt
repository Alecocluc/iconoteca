package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CassetteTape: ImageVector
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
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 224f, 44f)
                close()
                moveTo(86.42f, 188f)
                lineToRelative(8f, -12f)
                horizontalLineToRelative(67.16f)
                lineToRelative(8f, 12f)
                close()
                moveTo(220f, 188f)
                horizontalLineTo(198.42f)
                lineToRelative(-18.06f, -27.09f)
                arcTo(20f, 20f, 0f, false, false, 163.72f, 152f)
                horizontalLineTo(92.28f)
                arcToRelative(20f, 20f, 0f, false, false, -16.64f, 8.91f)
                lineTo(57.58f, 188f)
                horizontalLineTo(36f)
                verticalLineTo(68f)
                horizontalLineTo(220f)
                close()
                moveTo(78f, 140f)
                horizontalLineTo(178f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, -60f)
                horizontalLineTo(78f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, 60f)
                close()
                moveToRelative(34f, -24f)
                verticalLineTo(104f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(72f, -6f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(168f)
                verticalLineTo(104f)
                horizontalLineToRelative(10f)
                arcTo(6f, 6f, 0f, false, true, 184f, 110f)
                close()
                moveTo(78f, 104f)
                horizontalLineTo(88f)
                verticalLineToRelative(12f)
                horizontalLineTo(78f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
            }
        }.build()
        return _CassetteTape!!
    }

@Suppress("ObjectPropertyName")
private var _CassetteTape: ImageVector? = null
