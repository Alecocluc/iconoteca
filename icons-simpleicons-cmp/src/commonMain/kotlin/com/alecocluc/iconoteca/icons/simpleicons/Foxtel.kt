package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Foxtel: ImageVector
    get() {
        if (_Foxtel != null) {
            return _Foxtel!!
        }
        _Foxtel = ImageVector.Builder(
            name = "Foxtel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.867f, 10.631f)
                lineToRelative(0.341f, -1.024f)
                horizontalLineTo(0f)
                verticalLineToRelative(4.779f)
                horizontalLineToRelative(1.16f)
                verticalLineToRelative(-1.72f)
                horizontalLineToRelative(1.434f)
                lineToRelative(0.341f, -1.024f)
                horizontalLineTo(1.16f)
                verticalLineToRelative(-1.01f)
                close()
                moveToRelative(3.03f, -1.085f)
                arcToRelative(2.454f, 2.454f, 0f, true, false, -0.006f, 4.908f)
                arcToRelative(2.454f, 2.454f, 0f, false, false, 0.007f, -4.908f)
                close()
                moveToRelative(0f, 3.74f)
                arcToRelative(1.287f, 1.287f, 0f, true, true, -0.007f, -2.574f)
                arcToRelative(1.287f, 1.287f, 0f, false, true, 0.008f, 2.575f)
                close()
                moveToRelative(6.506f, -3.679f)
                horizontalLineToRelative(-1.297f)
                lineToRelative(-0.812f, 1.304f)
                lineToRelative(-0.82f, -1.304f)
                horizontalLineTo(8.177f)
                lineToRelative(1.468f, 2.335f)
                lineToRelative(-1.536f, 2.444f)
                horizontalLineToRelative(1.297f)
                lineToRelative(0.888f, -1.405f)
                lineToRelative(0.88f, 1.405f)
                horizontalLineToRelative(1.297f)
                lineToRelative(-1.529f, -2.444f)
                close()
                moveToRelative(0.102f, 1.024f)
                horizontalLineToRelative(1.413f)
                verticalLineToRelative(3.755f)
                horizontalLineToRelative(1.16f)
                verticalLineTo(10.63f)
                horizontalLineToRelative(1.23f)
                verticalLineTo(9.607f)
                horizontalLineToRelative(-3.16f)
                close()
                moveToRelative(7.304f, 0f)
                lineToRelative(0.341f, -1.024f)
                horizontalLineToRelative(-3.208f)
                verticalLineToRelative(4.779f)
                horizontalLineToRelative(2.867f)
                lineToRelative(0.341f, -1.024f)
                horizontalLineToRelative(-2.046f)
                verticalLineToRelative(-0.915f)
                horizontalLineToRelative(1.432f)
                lineToRelative(0.341f, -1.024f)
                horizontalLineToRelative(-1.773f)
                verticalLineToRelative(-0.792f)
                close()
                moveToRelative(2.143f, 2.73f)
                verticalLineTo(9.608f)
                horizontalLineToRelative(-1.16f)
                verticalLineToRelative(4.779f)
                horizontalLineToRelative(2.867f)
                lineTo(24f, 13.362f)
                close()
            }
        }.build()
        return _Foxtel!!
    }

@Suppress("ObjectPropertyName")
private var _Foxtel: ImageVector? = null
