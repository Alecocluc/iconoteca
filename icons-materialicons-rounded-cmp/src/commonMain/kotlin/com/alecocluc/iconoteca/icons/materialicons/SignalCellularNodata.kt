package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SignalCellularNodata: ImageVector
    get() {
        if (_SignalCellularNodata != null) {
            return _SignalCellularNodata!!
        }
        _SignalCellularNodata = ImageVector.Builder(
            name = "SignalCellularNodata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 13f)
                horizontalLineToRelative(-7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(7f)
                horizontalLineTo(4.41f)
                curveToRelative(-0.89f, 0f, -1.34f, -1.08f, -0.71f, -1.71f)
                lineTo(20.29f, 3.71f)
                curveToRelative(0.63f, -0.63f, 1.71f, -0.19f, 1.71f, 0.7f)
                verticalLineTo(13f)
                close()
                moveToRelative(-1.7f, 1.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(17.5f, 16.1f)
                lineToRelative(-1.39f, -1.39f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(1.39f, 1.39f)
                lineToRelative(-1.39f, 1.39f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(1.39f, -1.38f)
                lineToRelative(1.39f, 1.38f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-1.38f, -1.39f)
                lineToRelative(1.38f, -1.39f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
            }
        }.build()
        return _SignalCellularNodata!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularNodata: ImageVector? = null
