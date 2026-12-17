package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Couch12: ImageVector
    get() {
        if (_Couch12 != null) {
            return _Couch12!!
        }
        _Couch12 = ImageVector.Builder(
            name = "Couch12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(1.17f)
                curveToRelative(-0.6f, 0.28f, -1f, 0.88f, -1f, 1.58f)
                verticalLineTo(8.5f)
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                verticalLineToRelative(0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.59f)
                curveToRelative(0.58f, -0.2f, 1f, -0.76f, 1f, -1.41f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.7f, -0.4f, -1.3f, -1f, -1.58f)
                verticalLineTo(3.5f)
                curveTo(10f, 2.67f, 9.33f, 2f, 8.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(6f, 7f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(9f, 4.52f)
                curveToRelative(-0.77f, 0.1f, -1.37f, 0.71f, -1.48f, 1.48f)
                horizontalLineTo(4.48f)
                arcTo(1.75f, 1.75f, 0f, false, false, 3f, 4.52f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.02f)
                close()
            }
        }.build()
        return _Couch12!!
    }

@Suppress("ObjectPropertyName")
private var _Couch12: ImageVector? = null
