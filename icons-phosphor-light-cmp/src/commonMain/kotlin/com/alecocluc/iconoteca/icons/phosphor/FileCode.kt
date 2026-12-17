package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileCode: ImageVector
    get() {
        if (_FileCode != null) {
            return _FileCode!!
        }
        _FileCode = ImageVector.Builder(
            name = "FileCode",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.24f, 147.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(167.51f, 152f)
                lineToRelative(-19.75f, -19.76f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                close()
                moveToRelative(-72f, -24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(24f, 24f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                lineTo(88.49f, 152f)
                lineToRelative(19.75f, -19.76f)
                arcTo(6f, 6f, 0f, false, false, 108.24f, 123.76f)
                close()
                moveTo(214f, 88f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 56f, 26f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, 4.25f, 1.76f)
                lineToRelative(56f, 56f)
                arcTo(6f, 6f, 0f, false, true, 214f, 88f)
                close()
                moveToRelative(-56f, -6f)
                horizontalLineToRelative(35.52f)
                lineTo(158f, 46.48f)
                close()
                moveToRelative(44f, 134f)
                verticalLineTo(94f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(38f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(200f)
                arcTo(2f, 2f, 0f, false, false, 202f, 216f)
                close()
            }
        }.build()
        return _FileCode!!
    }

@Suppress("ObjectPropertyName")
private var _FileCode: ImageVector? = null
