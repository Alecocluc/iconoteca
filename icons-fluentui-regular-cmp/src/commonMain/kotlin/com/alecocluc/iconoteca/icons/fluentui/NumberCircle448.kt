package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle448: ImageVector
    get() {
        if (_NumberCircle448 != null) {
            return _NumberCircle448!!
        }
        _NumberCircle448 = ImageVector.Builder(
            name = "NumberCircle448",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(3.5f, 10.58f)
                arcToRelative(1.65f, 1.65f, 0f, false, false, -3.03f, -0.91f)
                lineToRelative(-9.2f, 13.92f)
                arcTo(1.55f, 1.55f, 0f, false, false, 16.56f, 30f)
                horizontalLineTo(25f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(30f)
                horizontalLineToRelative(2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(27.5f)
                verticalLineTo(14.58f)
                close()
                moveTo(25f, 17.41f)
                verticalLineTo(27.5f)
                horizontalLineToRelative(-6.67f)
                lineTo(25f, 17.4f)
                close()
            }
        }.build()
        return _NumberCircle448!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle448: ImageVector? = null
