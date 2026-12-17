package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonChat24: ImageVector
    get() {
        if (_PersonChat24 != null) {
            return _PersonChat24!!
        }
        _PersonChat24 = ImageVector.Builder(
            name = "PersonChat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 17.5f)
                curveToRelative(0f, -1.29f, 0.37f, -2.5f, 1.02f, -3.5f)
                horizontalLineTo(6.25f)
                curveTo(5f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveToRelative(1.4f, 1.96f, 3.62f, 3.03f, 6.58f, 3.2f)
                lineToRelative(0.52f, -1.7f)
                arcTo(6.48f, 6.48f, 0f, false, true, 11f, 17.5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(11f, 15.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -8.17f, 4.81f)
                lineToRelative(-2.19f, 0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.63f)
                lineToRelative(0.67f, -2.18f)
                arcTo(5.5f, 5.5f, 0f, true, true, 23f, 17.5f)
                close()
                moveTo(15.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _PersonChat24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonChat24: ImageVector? = null
