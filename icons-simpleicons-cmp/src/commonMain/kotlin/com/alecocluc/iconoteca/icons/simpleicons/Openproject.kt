package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openproject: ImageVector
    get() {
        if (_Openproject != null) {
            return _Openproject!!
        }
        _Openproject = ImageVector.Builder(
            name = "Openproject",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.35f, 0.37f)
                horizontalLineToRelative(-1.86f)
                arcToRelative(4.628f, 4.628f, 0f, false, false, -4.652f, 4.624f)
                verticalLineToRelative(5.609f)
                horizontalLineTo(4.652f)
                arcTo(4.628f, 4.628f, 0f, false, false, 0f, 15.23f)
                verticalLineToRelative(3.721f)
                curveToRelative(0f, 2.569f, 2.083f, 4.679f, 4.652f, 4.679f)
                horizontalLineToRelative(1.86f)
                curveToRelative(2.57f, 0f, 4.652f, -2.11f, 4.652f, -4.679f)
                verticalLineToRelative(-3.72f)
                curveToRelative(0f, -0.063f, 0f, -0.158f, -0.005f, -0.158f)
                horizontalLineTo(8.373f)
                verticalLineToRelative(3.88f)
                curveToRelative(0f, 1.026f, -0.835f, 1.886f, -1.861f, 1.886f)
                horizontalLineToRelative(-1.86f)
                curveToRelative(-1.027f, 0f, -1.861f, -0.864f, -1.861f, -1.886f)
                verticalLineTo(15.23f)
                arcToRelative(1.839f, 1.839f, 0f, false, true, 1.86f, -1.833f)
                horizontalLineToRelative(14.697f)
                curveToRelative(2.57f, 0f, 4.652f, -2.11f, 4.652f, -4.679f)
                verticalLineTo(4.997f)
                arcTo(4.628f, 4.628f, 0f, false, false, 19.35f, 0.37f)
                close()
                moveToRelative(1.861f, 8.345f)
                curveToRelative(0f, 1.026f, -0.835f, 1.886f, -1.861f, 1.886f)
                horizontalLineToRelative(-3.721f)
                verticalLineTo(4.997f)
                arcToRelative(1.839f, 1.839f, 0f, false, true, 1.86f, -1.833f)
                horizontalLineToRelative(1.86f)
                arcToRelative(1.839f, 1.839f, 0f, false, true, 1.862f, 1.833f)
                close()
                moveToRelative(-8.373f, 9.706f)
                arcToRelative(0.236f, 0.236f, 0f, false, false, 0f, 0.03f)
                curveToRelative(0f, 0.746f, 0.629f, 1.344f, 1.396f, 1.344f)
                curveToRelative(0.767f, 0f, 1.395f, -0.594f, 1.395f, -1.34f)
                arcToRelative(0.188f, 0.188f, 0f, false, false, 0f, -0.034f)
                verticalLineToRelative(-3.35f)
                horizontalLineToRelative(-2.791f)
                close()
            }
        }.build()
        return _Openproject!!
    }

@Suppress("ObjectPropertyName")
private var _Openproject: ImageVector? = null
