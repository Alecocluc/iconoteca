package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Amd: ImageVector
    get() {
        if (_Amd != null) {
            return _Amd!!
        }
        _Amd = ImageVector.Builder(
            name = "Amd",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.324f, 9.137f)
                lineToRelative(1.559f, 1.56f)
                horizontalLineToRelative(2.556f)
                verticalLineToRelative(2.557f)
                lineTo(24f, 14.814f)
                verticalLineTo(9.137f)
                close()
                moveTo(2f, 9.52f)
                lineToRelative(-2f, 4.96f)
                horizontalLineToRelative(1.309f)
                lineToRelative(0.37f, -0.982f)
                horizontalLineTo(3.9f)
                lineToRelative(0.408f, 0.982f)
                horizontalLineToRelative(1.338f)
                lineTo(3.432f, 9.52f)
                close()
                moveToRelative(4.209f, 0f)
                verticalLineToRelative(4.955f)
                horizontalLineToRelative(1.238f)
                verticalLineToRelative(-3.092f)
                lineToRelative(1.338f, 1.562f)
                horizontalLineToRelative(0.188f)
                lineToRelative(1.338f, -1.556f)
                verticalLineToRelative(3.091f)
                horizontalLineToRelative(1.238f)
                verticalLineTo(9.52f)
                horizontalLineTo(10.47f)
                lineToRelative(-1.592f, 1.845f)
                lineTo(7.287f, 9.52f)
                close()
                moveToRelative(6.283f, 0f)
                verticalLineToRelative(4.96f)
                horizontalLineToRelative(2.057f)
                curveToRelative(1.979f, 0f, 2.88f, -1.046f, 2.88f, -2.472f)
                curveToRelative(0f, -1.36f, -0.937f, -2.488f, -2.747f, -2.488f)
                close()
                moveToRelative(1.237f, 0.91f)
                horizontalLineToRelative(0.792f)
                curveToRelative(1.17f, 0f, 1.63f, 0.711f, 1.63f, 1.57f)
                curveToRelative(0f, 0.728f, -0.372f, 1.572f, -1.616f, 1.572f)
                horizontalLineToRelative(-0.806f)
                close()
                moveToRelative(-10.985f, 0.273f)
                lineToRelative(0.791f, 1.932f)
                horizontalLineTo(2.008f)
                close()
                moveToRelative(17.137f, 0.307f)
                lineToRelative(-1.604f, 1.603f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(2.246f)
                lineToRelative(1.604f, -1.607f)
                horizontalLineToRelative(-2.246f)
                close()
            }
        }.build()
        return _Amd!!
    }

@Suppress("ObjectPropertyName")
private var _Amd: ImageVector? = null
