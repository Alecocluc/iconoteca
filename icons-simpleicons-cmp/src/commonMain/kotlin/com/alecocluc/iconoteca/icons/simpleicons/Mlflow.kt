package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mlflow: ImageVector
    get() {
        if (_Mlflow != null) {
            return _Mlflow!!
        }
        _Mlflow = ImageVector.Builder(
            name = "Mlflow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.883f, 0.002f)
                arcToRelative(12.044f, 12.044f, 0f, false, false, -9.326f, 19.463f)
                lineToRelative(3.668f, -2.694f)
                arcTo(7.573f, 7.573f, 0f, false, true, 12.043f, 4.45f)
                verticalLineToRelative(2.867f)
                lineToRelative(6.908f, -5.14f)
                arcTo(12.012f, 12.012f, 0f, false, false, 11.883f, 0.002f)
                close()
                moveToRelative(9.562f, 4.533f)
                lineTo(17.777f, 7.23f)
                arcToRelative(7.573f, 7.573f, 0f, false, true, -5.818f, 12.322f)
                verticalLineToRelative(-2.867f)
                lineToRelative(-6.908f, 5.14f)
                arcToRelative(12.046f, 12.046f, 0f, false, false, 16.394f, -17.29f)
                close()
            }
        }.build()
        return _Mlflow!!
    }

@Suppress("ObjectPropertyName")
private var _Mlflow: ImageVector? = null
