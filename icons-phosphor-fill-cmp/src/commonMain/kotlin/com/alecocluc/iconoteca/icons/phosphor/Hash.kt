package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Hash: ImageVector
    get() {
        if (_Hash != null) {
            return _Hash!!
        }
        _Hash = ImageVector.Builder(
            name = "Hash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116.25f, 112f)
                horizontalLineToRelative(31.5f)
                lineToRelative(-8f, 32f)
                horizontalLineToRelative(-31.5f)
                close()
                moveTo(224f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveToRelative(-16f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(168.25f)
                lineToRelative(7.51f, -30.06f)
                arcToRelative(8f, 8f, 0f, false, false, -15.52f, -3.88f)
                lineTo(151.75f, 96f)
                horizontalLineToRelative(-31.5f)
                lineToRelative(7.51f, -30.06f)
                arcToRelative(8f, 8f, 0f, false, false, -15.52f, -3.88f)
                lineTo(103.75f, 96f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(99.75f)
                lineToRelative(-8f, 32f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(87.75f)
                lineToRelative(-7.51f, 30.06f)
                arcToRelative(8f, 8f, 0f, false, false, 5.82f, 9.7f)
                arcToRelative(8.13f, 8.13f, 0f, false, false, 2f, 0.24f)
                arcToRelative(8f, 8f, 0f, false, false, 7.75f, -6.06f)
                lineTo(104.25f, 160f)
                horizontalLineToRelative(31.5f)
                lineToRelative(-7.51f, 30.06f)
                arcToRelative(8f, 8f, 0f, false, false, 5.82f, 9.7f)
                arcTo(8.13f, 8.13f, 0f, false, false, 136f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, 7.75f, -6.06f)
                lineTo(152.25f, 160f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(156.25f)
                lineToRelative(8f, -32f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, false, 208f, 104f)
                close()
            }
        }.build()
        return _Hash!!
    }

@Suppress("ObjectPropertyName")
private var _Hash: ImageVector? = null
