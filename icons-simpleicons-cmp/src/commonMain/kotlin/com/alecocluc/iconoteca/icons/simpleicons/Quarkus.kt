package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Quarkus: ImageVector
    get() {
        if (_Quarkus != null) {
            return _Quarkus!!
        }
        _Quarkus = ImageVector.Builder(
            name = "Quarkus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.981f, 0f)
                arcTo(3.993f, 3.993f, 0f, false, false, 0f, 3.981f)
                verticalLineTo(20.02f)
                arcTo(3.993f, 3.993f, 0f, false, false, 3.981f, 24f)
                horizontalLineToRelative(10.983f)
                lineTo(12f, 16.8f)
                lineToRelative(-2.15f, 4.546f)
                horizontalLineTo(3.98f)
                curveToRelative(-0.72f, 0f, -1.327f, -0.608f, -1.327f, -1.327f)
                verticalLineTo(3.98f)
                curveToRelative(0f, -0.72f, 0.608f, -1.327f, 1.327f, -1.327f)
                horizontalLineToRelative(16.04f)
                curveToRelative(0.72f, 0f, 1.327f, 0.608f, 1.327f, 1.327f)
                verticalLineToRelative(16.04f)
                curveToRelative(0f, 0.72f, -0.608f, 1.327f, -1.327f, 1.327f)
                horizontalLineToRelative(-3.48f)
                lineTo(17.63f, 24f)
                horizontalLineToRelative(2.388f)
                arcTo(3.993f, 3.993f, 0f, false, false, 24f, 20.019f)
                verticalLineTo(3.98f)
                arcTo(3.993f, 3.993f, 0f, false, false, 20.019f, 0f)
                close()
                moveToRelative(4.324f, 4.217f)
                verticalLineToRelative(3.858f)
                lineToRelative(3.341f, -1.93f)
                close()
                moveToRelative(7.39f, 0f)
                lineToRelative(-3.341f, 1.929f)
                lineToRelative(3.34f, 1.929f)
                close()
                moveTo(12f, 6.35f)
                lineTo(8.305f, 8.483f)
                lineTo(12f, 10.617f)
                lineToRelative(3.695f, -2.134f)
                close()
                moveTo(8.104f, 8.832f)
                verticalLineToRelative(4.266f)
                lineToRelative(3.695f, 2.133f)
                verticalLineToRelative(-4.266f)
                close()
                moveToRelative(7.792f, 0f)
                lineTo(12.2f, 10.965f)
                verticalLineToRelative(4.266f)
                lineToRelative(3.695f, -2.133f)
                close()
                moveToRelative(-8.146f, 0.204f)
                lineToRelative(-3.34f, 1.93f)
                lineToRelative(3.34f, 1.928f)
                close()
                moveToRelative(8.5f, 0f)
                verticalLineToRelative(3.858f)
                lineToRelative(3.34f, -1.929f)
                close()
                moveToRelative(-8.146f, 4.47f)
                verticalLineToRelative(3.859f)
                lineToRelative(3.341f, -1.93f)
                close()
                moveToRelative(7.792f, 0f)
                lineToRelative(-3.341f, 1.93f)
                lineToRelative(3.34f, 1.929f)
                close()
            }
        }.build()
        return _Quarkus!!
    }

@Suppress("ObjectPropertyName")
private var _Quarkus: ImageVector? = null
