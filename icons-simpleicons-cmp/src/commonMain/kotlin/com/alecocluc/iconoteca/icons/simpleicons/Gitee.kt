package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gitee: ImageVector
    get() {
        if (_Gitee != null) {
            return _Gitee!!
        }
        _Gitee = ImageVector.Builder(
            name = "Gitee",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.984f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -0.016f, 0f)
                close()
                moveToRelative(6.09f, 5.333f)
                curveToRelative(0.328f, 0f, 0.593f, 0.266f, 0.592f, 0.593f)
                verticalLineToRelative(1.482f)
                arcToRelative(0.594f, 0.594f, 0f, false, true, -0.593f, 0.592f)
                horizontalLineTo(9.777f)
                curveToRelative(-0.982f, 0f, -1.778f, 0.796f, -1.778f, 1.778f)
                verticalLineToRelative(5.63f)
                curveToRelative(0f, 0.327f, 0.266f, 0.592f, 0.593f, 0.592f)
                horizontalLineToRelative(5.63f)
                curveToRelative(0.982f, 0f, 1.778f, -0.796f, 1.778f, -1.778f)
                verticalLineToRelative(-0.296f)
                arcToRelative(0.593f, 0.593f, 0f, false, false, -0.592f, -0.593f)
                horizontalLineToRelative(-4.15f)
                arcToRelative(0.592f, 0.592f, 0f, false, true, -0.592f, -0.592f)
                verticalLineToRelative(-1.482f)
                arcToRelative(0.593f, 0.593f, 0f, false, true, 0.593f, -0.592f)
                horizontalLineToRelative(6.815f)
                curveToRelative(0.327f, 0f, 0.593f, 0.265f, 0.593f, 0.592f)
                verticalLineToRelative(3.408f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(5.926f)
                arcToRelative(0.593f, 0.593f, 0f, false, true, -0.593f, -0.593f)
                verticalLineTo(9.778f)
                arcToRelative(4.444f, 4.444f, 0f, false, true, 4.445f, -4.444f)
                horizontalLineToRelative(8.296f)
                close()
            }
        }.build()
        return _Gitee!!
    }

@Suppress("ObjectPropertyName")
private var _Gitee: ImageVector? = null
