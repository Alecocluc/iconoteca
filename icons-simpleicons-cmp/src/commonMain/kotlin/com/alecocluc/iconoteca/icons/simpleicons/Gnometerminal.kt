package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gnometerminal: ImageVector
    get() {
        if (_Gnometerminal != null) {
            return _Gnometerminal!!
        }
        _Gnometerminal = ImageVector.Builder(
            name = "Gnometerminal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.846f, 0f)
                arcTo(1.841f, 1.841f, 0f, false, false, 0f, 1.846f)
                verticalLineToRelative(18.463f)
                curveToRelative(0f, 1.022f, 0.823f, 1.845f, 1.846f, 1.845f)
                horizontalLineToRelative(20.308f)
                arcTo(1.841f, 1.841f, 0f, false, false, 24f, 20.31f)
                verticalLineTo(1.846f)
                arcTo(1.841f, 1.841f, 0f, false, false, 22.154f, 0f)
                horizontalLineTo(1.846f)
                close()
                moveToRelative(0f, 0.924f)
                horizontalLineToRelative(20.308f)
                curveToRelative(0.512f, 0f, 0.922f, 0.41f, 0.922f, 0.922f)
                verticalLineToRelative(18.463f)
                curveToRelative(0f, 0.511f, -0.41f, 0.921f, -0.922f, 0.921f)
                horizontalLineTo(1.846f)
                arcToRelative(0.919f, 0.919f, 0f, false, true, -0.922f, -0.921f)
                verticalLineTo(1.846f)
                curveToRelative(0f, -0.512f, 0.41f, -0.922f, 0.922f, -0.922f)
                close()
                moveToRelative(0f, 0.922f)
                verticalLineToRelative(18.463f)
                horizontalLineToRelative(20.308f)
                verticalLineTo(1.846f)
                horizontalLineTo(1.846f)
                close()
                moveToRelative(1.845f, 2.14f)
                lineToRelative(3.235f, 1.758f)
                verticalLineToRelative(0.836f)
                lineTo(3.69f, 8.477f)
                verticalLineTo(7.385f)
                lineToRelative(2.243f, -1.207f)
                verticalLineToRelative(-0.033f)
                lineTo(3.69f, 5.076f)
                verticalLineToRelative(-1.09f)
                close()
                moveTo(7.846f, 9.23f)
                horizontalLineToRelative(3.693f)
                verticalLineToRelative(0.924f)
                horizontalLineTo(7.846f)
                verticalLineTo(9.23f)
                close()
                moveTo(0f, 21.736f)
                verticalLineToRelative(0.418f)
                curveTo(0f, 23.177f, 0.823f, 24f, 1.846f, 24f)
                horizontalLineToRelative(20.308f)
                arcTo(1.841f, 1.841f, 0f, false, false, 24f, 22.154f)
                verticalLineToRelative(-0.418f)
                arcToRelative(2.334f, 2.334f, 0f, false, true, -1.846f, 0.918f)
                horizontalLineTo(1.846f)
                arcTo(2.334f, 2.334f, 0f, false, true, 0f, 21.736f)
                close()
            }
        }.build()
        return _Gnometerminal!!
    }

@Suppress("ObjectPropertyName")
private var _Gnometerminal: ImageVector? = null
