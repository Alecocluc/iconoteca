package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CornersIn: ImageVector
    get() {
        if (_CornersIn != null) {
            return _CornersIn!!
        }
        _CornersIn = ImageVector.Builder(
            name = "CornersIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 96f)
                horizontalLineTo(160f)
                verticalLineTo(48f)
                close()
                moveTo(96f, 208f)
                verticalLineTo(160f)
                horizontalLineTo(48f)
                close()
                moveToRelative(64f, 0f)
                lineToRelative(48f, -48f)
                horizontalLineTo(160f)
                close()
                moveTo(96f, 96f)
                verticalLineTo(48f)
                lineTo(48f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 104f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 152f, 48f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 160f, 104f)
                close()
                moveToRelative(8f, -36.69f)
                lineTo(188.69f, 88f)
                horizontalLineTo(168f)
                close()
                moveTo(96f, 152f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 104f, 208f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 96f, 152f)
                close()
                moveToRelative(-8f, 36.69f)
                lineTo(67.31f, 168f)
                horizontalLineTo(88f)
                close()
                moveTo(208f, 152f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 152f)
                close()
                moveToRelative(-40f, 36.69f)
                verticalLineTo(168f)
                horizontalLineToRelative(20.69f)
                close()
                moveTo(99.06f, 40.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 48f, 104f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 99.06f, 40.61f)
                close()
                moveTo(88f, 88f)
                horizontalLineTo(67.31f)
                lineTo(88f, 67.31f)
                close()
            }
        }.build()
        return _CornersIn!!
    }

@Suppress("ObjectPropertyName")
private var _CornersIn: ImageVector? = null
