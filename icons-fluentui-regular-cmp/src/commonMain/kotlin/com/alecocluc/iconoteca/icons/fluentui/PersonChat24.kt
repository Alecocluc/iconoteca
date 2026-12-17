package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonChat24: ImageVector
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
                moveTo(11.31f, 15.5f)
                curveToRelative(0.17f, -0.54f, 0.41f, -1.04f, 0.7f, -1.5f)
                horizontalLineTo(6.26f)
                curveTo(5f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveToRelative(1.41f, 1.65f, 3.49f, 2.55f, 6.19f, 2.71f)
                lineToRelative(0.45f, -1.48f)
                curveToRelative(-2.5f, -0.08f, -4.32f, -0.82f, -5.5f, -2.2f)
                curveToRelative(-0.35f, -0.41f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.06f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(11f, 14f)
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
