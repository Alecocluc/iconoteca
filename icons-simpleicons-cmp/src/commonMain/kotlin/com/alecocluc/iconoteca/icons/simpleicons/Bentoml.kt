package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bentoml: ImageVector
    get() {
        if (_Bentoml != null) {
            return _Bentoml!!
        }
        _Bentoml = ImageVector.Builder(
            name = "Bentoml",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.3f, 11f)
                arcToRelative(1.1f, 1.1f, 0f, true, false, 0f, -2.2f)
                arcToRelative(1.1f, 1.1f, 0f, false, false, 0f, 2.2f)
                close()
                moveToRelative(-4.4f, 0f)
                arcToRelative(1.1f, 1.1f, 0f, true, false, 0f, -2.2f)
                arcToRelative(1.1f, 1.1f, 0f, false, false, 0f, 2.2f)
                close()
                moveTo(5.67f, 0f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, -0.815f, 0.318f)
                lineTo(0.386f, 4.444f)
                arcTo(1.2f, 1.2f, 0f, false, false, 0f, 5.325f)
                verticalLineTo(22.4f)
                arcTo(1.6f, 1.6f, 0f, false, false, 1.6f, 24f)
                horizontalLineToRelative(17.048f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0.911f, -0.42f)
                lineToRelative(4.152f, -4.843f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0.289f, -0.781f)
                verticalLineTo(1.6f)
                arcTo(1.6f, 1.6f, 0f, false, false, 22.4f, 0f)
                close()
                moveTo(6f, 0.6f)
                horizontalLineToRelative(16.2f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.2f, 1.2f)
                verticalLineToRelative(15.8f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -1.6f, 1.6f)
                horizontalLineTo(6f)
                arcTo(1.2f, 1.2f, 0f, false, true, 4.8f, 18f)
                verticalLineTo(1.8f)
                arcTo(1.2f, 1.2f, 0f, false, true, 6f, 0.6f)
                close()
            }
        }.build()
        return _Bentoml!!
    }

@Suppress("ObjectPropertyName")
private var _Bentoml: ImageVector? = null
