package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle424: ImageVector
    get() {
        if (_NumberCircle424 != null) {
            return _NumberCircle424!!
        }
        _NumberCircle424 = ImageVector.Builder(
            name = "NumberCircle424",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(2.5f, 5.69f)
                curveToRelative(0f, -1.1f, -1.43f, -1.52f, -2.02f, -0.6f)
                lineToRelative(-4.16f, 6.45f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0.8f, 1.46f)
                horizontalLineTo(13f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.75f)
                verticalLineTo(7.69f)
                close()
                moveTo(13f, 9.05f)
                verticalLineToRelative(4.45f)
                horizontalLineToRelative(-2.87f)
                lineTo(13f, 9.05f)
                close()
            }
        }.build()
        return _NumberCircle424!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle424: ImageVector? = null
