package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAdd24: ImageVector
    get() {
        if (_PersonAdd24 != null) {
            return _PersonAdd24!!
        }
        _PersonAdd24 = ImageVector.Builder(
            name = "PersonAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 17.5f)
                curveToRelative(0f, -1.29f, 0.38f, -2.49f, 1.02f, -3.5f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(4.06f, 20.92f, 6.58f, 22f, 10f, 22f)
                curveToRelative(0.93f, 0f, 1.8f, -0.08f, 2.6f, -0.24f)
                arcTo(6.48f, 6.48f, 0f, false, true, 11f, 17.5f)
                close()
                moveTo(15f, 7f)
                arcTo(5f, 5f, 0f, true, false, 5f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(8f, 10.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.41f, 14f)
                horizontalLineToRelative(0.18f)
                curveToRelative(0.2f, 0.05f, 0.37f, 0.2f, 0.4f, 0.41f)
                lineToRelative(0.01f, 0.09f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.6f)
                curveToRelative(0.2f, 0.05f, 0.36f, 0.2f, 0.4f, 0.41f)
                verticalLineToRelative(0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.4f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(18f)
                verticalLineToRelative(2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.4f)
                lineToRelative(-0.09f, 0.01f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.41f)
                lineTo(17f, 20.5f)
                verticalLineTo(18f)
                horizontalLineTo(14.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.41f)
                verticalLineToRelative(-0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, -0.4f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.4f)
                close()
            }
        }.build()
        return _PersonAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAdd24: ImageVector? = null
