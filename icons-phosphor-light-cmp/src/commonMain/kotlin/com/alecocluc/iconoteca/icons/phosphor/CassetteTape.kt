package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CassetteTape: ImageVector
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
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 224f, 50f)
                close()
                moveTo(76f, 194f)
                lineToRelative(14.4f, -19.2f)
                arcTo(2f, 2f, 0f, false, true, 92f, 174f)
                horizontalLineToRelative(72f)
                arcToRelative(2f, 2f, 0f, false, true, 1.6f, 0.8f)
                lineTo(180f, 194f)
                close()
                moveToRelative(150f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(195f)
                lineToRelative(-19.8f, -26.4f)
                arcTo(14.06f, 14.06f, 0f, false, false, 164f, 162f)
                horizontalLineTo(92f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, -11.2f, 5.6f)
                lineTo(61f, 194f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(176f, 82f)
                horizontalLineTo(80f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, 60f)
                horizontalLineToRelative(96f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, -60f)
                close()
                moveTo(152f, 94f)
                arcToRelative(29.92f, 29.92f, 0f, false, false, 0f, 36f)
                horizontalLineTo(104f)
                arcToRelative(29.92f, 29.92f, 0f, false, false, 0f, -36f)
                close()
                moveTo(62f, 112f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 62f, 112f)
                close()
                moveToRelative(114f, 18f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 176f, 130f)
                close()
            }
        }.build()
        return _CassetteTape!!
    }

@Suppress("ObjectPropertyName")
private var _CassetteTape: ImageVector? = null
