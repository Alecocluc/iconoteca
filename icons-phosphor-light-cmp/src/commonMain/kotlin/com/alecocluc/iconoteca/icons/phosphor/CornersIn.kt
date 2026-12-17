package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CornersIn: ImageVector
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
            ) {
                moveTo(154f, 96f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(90f)
                horizontalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(160f)
                arcTo(6f, 6f, 0f, false, true, 154f, 96f)
                close()
                moveTo(96f, 154f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(90f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(160f)
                arcTo(6f, 6f, 0f, false, false, 96f, 154f)
                close()
                moveToRelative(112f, 0f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(166f)
                horizontalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(96f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(90f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(48f)
                arcTo(6f, 6f, 0f, false, false, 96f, 42f)
                close()
            }
        }.build()
        return _CornersIn!!
    }

@Suppress("ObjectPropertyName")
private var _CornersIn: ImageVector? = null
