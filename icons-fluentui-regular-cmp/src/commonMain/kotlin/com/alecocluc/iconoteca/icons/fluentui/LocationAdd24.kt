package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationAdd24: ImageVector
    get() {
        if (_LocationAdd24 != null) {
            return _LocationAdd24!!
        }
        _LocationAdd24 = ImageVector.Builder(
            name = "LocationAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 10.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(5.84f, 4.57f)
                arcToRelative(8.7f, 8.7f, 0f, false, true, 12.32f, 12.31f)
                lineToRelative(-1.19f, 1.18f)
                lineToRelative(-3.4f, 3.3f)
                curveToRelative(-0.88f, 0.85f, -2.26f, 0.85f, -3.13f, 0f)
                lineToRelative(-3.5f, -3.39f)
                arcToRelative(175f, 175f, 0f, false, true, -1.1f, -1.09f)
                arcToRelative(8.7f, 8.7f, 0f, false, true, 0f, -12.31f)
                close()
                moveTo(17.1f, 5.63f)
                arcToRelative(7.2f, 7.2f, 0f, true, false, -10.2f, 10.2f)
                lineToRelative(1.5f, 1.46f)
                lineToRelative(3.08f, 3f)
                curveToRelative(0.29f, 0.28f, 0.75f, 0.28f, 1.04f, 0f)
                lineToRelative(3.4f, -3.3f)
                lineToRelative(1.18f, -1.17f)
                arcToRelative(7.2f, 7.2f, 0f, false, false, 0f, -10.2f)
                close()
            }
        }.build()
        return _LocationAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAdd24: ImageVector? = null
