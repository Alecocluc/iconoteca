package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserList: ImageVector
    get() {
        if (_UserList != null) {
            return _UserList!!
        }
        _UserList = ImageVector.Builder(
            name = "UserList",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(120f, 104f)
                arcTo(40f, 40f, 0f, true, true, 80f, 64f)
                arcTo(40f, 40f, 0f, false, true, 120f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, true, 144f, 80f)
                close()
                moveToRelative(104f, 40f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-96.25f, 22f)
                arcToRelative(8f, 8f, 0f, false, true, -5.76f, 9.74f)
                arcToRelative(7.55f, 7.55f, 0f, false, true, -2f, 0.26f)
                arcToRelative(8f, 8f, 0f, false, true, -7.75f, -6f)
                curveToRelative(-6.16f, -23.94f, -30.34f, -42f, -56.25f, -42f)
                reflectiveCurveToRelative(-50.09f, 18.05f, -56.25f, 42f)
                arcToRelative(8f, 8f, 0f, false, true, -15.5f, -4f)
                curveToRelative(5.59f, -21.71f, 21.84f, -39.29f, 42.46f, -48f)
                arcToRelative(48f, 48f, 0f, true, true, 58.58f, 0f)
                curveTo(129.91f, 150.71f, 146.16f, 168.29f, 151.75f, 190f)
                close()
                moveTo(80f, 136f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 80f, 136f)
                close()
            }
        }.build()
        return _UserList!!
    }

@Suppress("ObjectPropertyName")
private var _UserList: ImageVector? = null
