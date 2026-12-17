package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Taipy: ImageVector
    get() {
        if (_Taipy != null) {
            return _Taipy!!
        }
        _Taipy = ImageVector.Builder(
            name = "Taipy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.273f, 4.153f)
                arcToRelative(0.971f, 0.971f, 0f, false, true, 0.917f, -0.65f)
                horizontalLineToRelative(21.325f)
                arcToRelative(0.486f, 0.486f, 0f, false, true, 0.458f, 0.646f)
                lineToRelative(-1.245f, 3.56f)
                arcToRelative(0.971f, 0.971f, 0f, false, true, -0.917f, 0.65f)
                horizontalLineTo(0.486f)
                arcToRelative(0.486f, 0.486f, 0f, false, true, -0.459f, -0.646f)
                close()
                moveToRelative(4.855f, 6.07f)
                arcToRelative(0.971f, 0.971f, 0f, false, true, 0.917f, -0.65f)
                horizontalLineToRelative(8.337f)
                arcToRelative(0.486f, 0.486f, 0f, false, true, 0.458f, 0.645f)
                lineToRelative(-1.245f, 3.56f)
                arcToRelative(0.971f, 0.971f, 0f, false, true, -0.917f, 0.65f)
                horizontalLineTo(5.341f)
                arcToRelative(0.486f, 0.486f, 0f, false, true, -0.458f, -0.646f)
                close()
                moveToRelative(2.698f, 6.068f)
                arcToRelative(0.971f, 0.971f, 0f, false, true, 0.917f, -0.65f)
                horizontalLineToRelative(3.482f)
                arcToRelative(0.486f, 0.486f, 0f, false, true, 0.458f, 0.646f)
                lineToRelative(-1.246f, 3.56f)
                arcToRelative(0.971f, 0.971f, 0f, false, true, -0.916f, 0.65f)
                horizontalLineTo(8.039f)
                arcToRelative(0.486f, 0.486f, 0f, false, true, -0.458f, -0.646f)
                close()
            }
        }.build()
        return _Taipy!!
    }

@Suppress("ObjectPropertyName")
private var _Taipy: ImageVector? = null
