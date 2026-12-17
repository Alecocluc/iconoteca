package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Share: ImageVector
    get() {
        if (_Share != null) {
            return _Share!!
        }
        _Share = ImageVector.Builder(
            name = "Share",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 104f)
                lineToRelative(-48f, 48f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 98.34f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 168f, 56f)
                verticalLineTo(96f)
                horizontalLineToRelative(-3f)
                arcTo(103.94f, 103.94f, 0f, false, false, 64.25f, 174f)
                arcToRelative(8f, 8f, 0f, false, false, 15.5f, 4f)
                arcTo(88f, 88f, 0f, false, true, 165f, 112f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 98.34f)
                close()
                moveTo(184f, 132.69f)
                verticalLineTo(75.31f)
                lineTo(212.69f, 104f)
                close()
                moveTo(200f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(208f)
                horizontalLineTo(192f)
                arcTo(8f, 8f, 0f, false, true, 200f, 216f)
                close()
            }
        }.build()
        return _Share!!
    }

@Suppress("ObjectPropertyName")
private var _Share: ImageVector? = null
