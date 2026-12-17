package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Fax20: ImageVector
    get() {
        if (_Fax20 != null) {
            return _Fax20!!
        }
        _Fax20 = ImageVector.Builder(
            name = "Fax20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(5.5f)
                curveToRelative(-0.22f, 0.3f, -0.38f, 0.63f, -0.45f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6.55f)
                curveToRelative(0.07f, 0.37f, 0.23f, 0.7f, 0.45f, 1f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(10f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(7f, 5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(1.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-7.88f, 1f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0f, -1.25f)
                close()
                moveToRelative(0f, 2.25f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0f, -1.25f)
                close()
                moveTo(8.5f, 13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, -1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 1.25f, 0f)
                close()
                moveToRelative(-0.63f, -3f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0f, -1.25f)
                close()
            }
        }.build()
        return _Fax20!!
    }

@Suppress("ObjectPropertyName")
private var _Fax20: ImageVector? = null
