package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Quiz24: ImageVector
    get() {
        if (_Quiz24 != null) {
            return _Quiz24!!
        }
        _Quiz24 = ImageVector.Builder(
            name = "Quiz24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-11f, 13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveTo(10f, 5f)
                curveToRelative(-0.3f, 0f, -0.58f, 0.18f, -0.7f, 0.46f)
                lineToRelative(-2.24f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, 0.57f)
                lineToRelative(0.43f, -1.03f)
                horizontalLineToRelative(2.26f)
                lineToRelative(0.42f, 1.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.56f)
                lineToRelative(-2.26f, -5.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 10f, 5f)
                close()
                moveToRelative(5.75f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(16.5f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-5.23f, 4f)
                horizontalLineTo(9.48f)
                lineTo(10f, 7.73f)
                lineTo(10.52f, 9f)
                close()
            }
        }.build()
        return _Quiz24!!
    }

@Suppress("ObjectPropertyName")
private var _Quiz24: ImageVector? = null
