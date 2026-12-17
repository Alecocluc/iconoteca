package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openstack: ImageVector
    get() {
        if (_Openstack != null) {
            return _Openstack!!
        }
        _Openstack = ImageVector.Builder(
            name = "Openstack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.575f, 9.29f)
                horizontalLineToRelative(5.418f)
                verticalLineToRelative(5.42f)
                horizontalLineToRelative(-5.418f)
                close()
                moveTo(0f, 9.29f)
                horizontalLineToRelative(5.419f)
                verticalLineToRelative(5.42f)
                horizontalLineTo(0f)
                close()
                moveToRelative(18.575f, 7.827f)
                arcToRelative(1.207f, 1.207f, 0f, false, true, -1.206f, 1.206f)
                horizontalLineTo(6.623f)
                arcToRelative(1.207f, 1.207f, 0f, false, true, -1.205f, -1.206f)
                verticalLineToRelative(-0.858f)
                horizontalLineTo(0f)
                verticalLineToRelative(5.252f)
                arcToRelative(2.236f, 2.236f, 0f, false, false, 2.229f, 2.23f)
                horizontalLineToRelative(19.53f)
                arcTo(2.237f, 2.237f, 0f, false, false, 24f, 21.512f)
                verticalLineTo(16.26f)
                horizontalLineToRelative(-5.425f)
                close()
                moveTo(21.763f, 0.258f)
                horizontalLineTo(2.233f)
                arcToRelative(2.236f, 2.236f, 0f, false, false, -2.23f, 2.23f)
                verticalLineTo(7.74f)
                horizontalLineToRelative(5.419f)
                verticalLineToRelative(-0.858f)
                arcToRelative(1.206f, 1.206f, 0f, false, true, 1.205f, -1.206f)
                horizontalLineToRelative(10.746f)
                arcToRelative(1.206f, 1.206f, 0f, false, true, 1.205f, 1.206f)
                verticalLineToRelative(0.858f)
                horizontalLineTo(24f)
                verticalLineTo(2.487f)
                arcTo(2.237f, 2.237f, 0f, false, false, 21.763f, 0.258f)
                close()
            }
        }.build()
        return _Openstack!!
    }

@Suppress("ObjectPropertyName")
private var _Openstack: ImageVector? = null
