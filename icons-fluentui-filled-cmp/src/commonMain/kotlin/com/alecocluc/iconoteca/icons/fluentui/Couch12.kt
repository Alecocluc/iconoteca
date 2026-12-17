package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Couch12: ImageVector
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
                moveTo(8.5f, 2f)
                horizontalLineToRelative(-5f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(0.51f)
                lineTo(2.25f, 4f)
                curveToRelative(1.16f, 0f, 2.11f, 0.88f, 2.24f, 2f)
                horizontalLineTo(7.5f)
                arcTo(2.25f, 2.25f, 0f, false, true, 10f, 4.01f)
                verticalLineTo(3.5f)
                curveTo(10f, 2.67f, 9.33f, 2f, 8.5f, 2f)
                close()
                moveToRelative(1.25f, 3f)
                curveToRelative(0.09f, 0f, 0.17f, 0f, 0.25f, 0.03f)
                curveToRelative(0.57f, 0.11f, 1f, 0.62f, 1f, 1.22f)
                verticalLineTo(8.5f)
                curveToRelative(0f, 0.65f, -0.42f, 1.2f, -1f, 1.41f)
                verticalLineToRelative(0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.59f)
                curveToRelative(-0.58f, -0.2f, -1f, -0.76f, -1f, -1.41f)
                verticalLineTo(6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                curveTo(8.5f, 5.56f, 9.06f, 5f, 9.75f, 5f)
                close()
            }
        }.build()
        return _Couch12!!
    }

@Suppress("ObjectPropertyName")
private var _Couch12: ImageVector? = null
