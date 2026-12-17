package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stackexchange: ImageVector
    get() {
        if (_Stackexchange != null) {
            return _Stackexchange!!
        }
        _Stackexchange = ImageVector.Builder(
            name = "Stackexchange",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.728f, 15.577f)
                verticalLineToRelative(1.036f)
                curveToRelative(0f, 1.754f, -1.395f, 3.177f, -3.1f, 3.177f)
                horizontalLineToRelative(-0.904f)
                lineTo(13.645f, 24f)
                verticalLineToRelative(-4.21f)
                horizontalLineTo(5.371f)
                curveToRelative(-1.704f, 0f, -3.099f, -1.423f, -3.099f, -3.181f)
                verticalLineToRelative(-1.032f)
                horizontalLineToRelative(19.456f)
                close()
                moveTo(2.275f, 10.463f)
                horizontalLineToRelative(19.323f)
                verticalLineToRelative(3.979f)
                horizontalLineTo(2.275f)
                verticalLineToRelative(-3.979f)
                close()
                moveToRelative(0f, -5.141f)
                horizontalLineToRelative(19.323f)
                verticalLineToRelative(3.979f)
                horizontalLineTo(2.275f)
                verticalLineTo(5.322f)
                close()
                moveTo(18.575f, 0f)
                curveToRelative(1.681f, 0f, 3.023f, 1.42f, 3.023f, 3.178f)
                verticalLineToRelative(1.034f)
                horizontalLineTo(2.275f)
                verticalLineTo(3.178f)
                curveTo(2.275f, 1.422f, 3.67f, 0f, 5.375f, 0f)
                horizontalLineToRelative(13.2f)
                close()
            }
        }.build()
        return _Stackexchange!!
    }

@Suppress("ObjectPropertyName")
private var _Stackexchange: ImageVector? = null
